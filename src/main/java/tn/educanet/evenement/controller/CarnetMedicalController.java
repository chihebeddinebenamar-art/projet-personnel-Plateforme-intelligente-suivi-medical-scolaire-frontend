package tn.educanet.evenement.controller;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tn.educanet.evenement.model.MaladieEleveRequestDto;
import tn.educanet.evenement.service.PlateformeApiService;
import tn.educanet.evenement.service.PlateformeViewService;
@Controller
public class CarnetMedicalController {

    private final PlateformeViewService plateformeViewService;
    private final PlateformeApiService plateformeApiService;

    public CarnetMedicalController(PlateformeViewService plateformeViewService,
                                   PlateformeApiService plateformeApiService) {
        this.plateformeViewService = plateformeViewService;
        this.plateformeApiService = plateformeApiService;
    }

    @GetMapping("/carnet-medical")
    public String carnetMedical(@RequestParam(required = false) Long eleveId,
                                @RequestParam(required = false) Long niveauId,
                                @RequestParam(required = false) Long classeId,
                                @RequestParam(required = false) String q,
                                @RequestParam(required = false) Long editMaladieId,
                                Model model) {

        plateformeViewService.prepareCarnetMedical(model);

        model.addAttribute("niveaux", plateformeApiService.listNiveaux(null, null));
        model.addAttribute("classes", plateformeApiService.listClasses(niveauId, null));

        List<tn.educanet.evenement.model.EleveDto> eleves =
                plateformeApiService.listEleves(niveauId, classeId, q);

        model.addAttribute("eleves", eleves);

        model.addAttribute("carnets", eleves.stream().map(e -> {
            CarnetRow row = new CarnetRow();
            row.setEleveId(e.getId());
            row.setEleveNomComplet((e.getNom() + " " + e.getPrenom()).trim());
            row.setNumeroParent(e.getNumeroParent());
            row.setClasseNom(e.getClasseNom());
            row.setNiveauNom(e.getNiveauNom());
            row.setPresent(plateformeApiService.isCarnetNumeriquePresent(e.getId()));
            row.setImageUrl("/api/eleves/" + e.getId() + "/carnet-numerique/image");
            return row;
        }).toList());

        if (eleveId != null) {
            model.addAttribute("fiche", plateformeApiService.ficheMedicale(eleveId));
            model.addAttribute("carnetImageUrl",
                    "/api/eleves/" + eleveId + "/carnet-numerique/image");
        }

        MaladieEleveRequestDto maladieForm = new MaladieEleveRequestDto();

        if (eleveId != null && editMaladieId != null) {
            plateformeApiService.listMaladiesByEleve(eleveId)
                    .stream()
                    .filter(m -> editMaladieId.equals(m.getId()))
                    .findFirst()
                    .ifPresent(m -> {
                        maladieForm.setType(m.getType());
                        maladieForm.setLibelle(m.getLibelle());
                        maladieForm.setDetails(m.getDetails());
                    });

            model.addAttribute("maladieEditId", editMaladieId);
        }

        model.addAttribute("maladieForm", maladieForm);

        return "educanet/carnet-medical";
    }

    @PostMapping("/carnet-medical/maladie")
    public String addMaladie(@RequestParam Long eleveId,
                             MaladieEleveRequestDto form,
                             RedirectAttributes ra) {

        plateformeApiService.createEleveMaladie(eleveId, form);
        ra.addFlashAttribute("successMessage", "Allergie / maladie ajoutée.");

        return redirectCarnetModal(eleveId);
    }

    @PostMapping("/carnet-medical/maladie/update")
    public String updateMaladie(@RequestParam Long eleveId,
                                @RequestParam Long id,
                                MaladieEleveRequestDto form,
                                RedirectAttributes ra) {

        plateformeApiService.updateEleveMaladie(eleveId, id, form);
        ra.addFlashAttribute("successMessage", "Entrée modifiée.");

        return redirectCarnetModal(eleveId);
    }

    @PostMapping("/carnet-medical/maladie/delete")
    public String deleteMaladie(@RequestParam Long eleveId,
                                @RequestParam Long id,
                                RedirectAttributes ra) {

        plateformeApiService.deleteEleveMaladie(eleveId, id);
        ra.addFlashAttribute("successMessage", "Entrée supprimée.");

        return redirectCarnetModal(eleveId);
    }

    @PostMapping("/carnet-medical/carnet-upload")
    public String uploadCarnet(@RequestParam Long eleveId,
                               @RequestParam(value = "file", required = false) MultipartFile[] files,
                               @RequestParam(required = false) String description,
                               RedirectAttributes ra) throws Exception {

        List<MultipartFile> uploaded = Arrays.stream(files != null ? files : new MultipartFile[0])
                .filter(f -> f != null && !f.isEmpty())
                .toList();

        if (!uploaded.isEmpty()) {
            for (int i = 0; i < uploaded.size(); i++) {
                MultipartFile file = uploaded.get(i);
                String ct = (file.getContentType() != null && !file.getContentType().isBlank())
                        ? file.getContentType()
                        : "application/octet-stream";

                String b64 = Base64.getEncoder().encodeToString(file.getBytes());
                String payload = "data:" + ct + ";base64," + b64;
                boolean last = (i == uploaded.size() - 1);
                plateformeApiService.uploadCarnetNumerique(eleveId, payload, last ? description : null);
            }
            ra.addFlashAttribute("successMessage",
                    uploaded.size() > 1 ? uploaded.size() + " photos du carnet importées." : "Carnet numérique importé.");
        } else if (plateformeApiService.isCarnetNumeriquePresent(eleveId)) {
            plateformeApiService.uploadCarnetNumerique(eleveId, null, description != null ? description : "");
            ra.addFlashAttribute("successMessage", "Description du carnet mise à jour.");
        }

        return redirectCarnetModalCarnetTab(eleveId);
    }

    @PostMapping("/carnet-medical/carnet-delete")
    public String deleteCarnet(@RequestParam Long eleveId,
                               RedirectAttributes ra) {

        plateformeApiService.deleteCarnetNumerique(eleveId);
        ra.addFlashAttribute("successMessage", "Photos du carnet supprimées.");

        return redirectCarnetModalCarnetTab(eleveId);
    }

    @PostMapping("/carnet-medical/carnet-photo-delete")
    public String deleteCarnetPhoto(@RequestParam Long eleveId,
                                    @RequestParam Long photoId,
                                    RedirectAttributes ra) {
        try {
            plateformeApiService.deleteCarnetNumeriquePhoto(eleveId, photoId);
            ra.addFlashAttribute("successMessage", "Photo supprimée.");
        } catch (Exception ex) {
            ra.addFlashAttribute("errorMessage", "Suppression de la photo impossible.");
        }
        return redirectCarnetModalCarnetTab(eleveId);
    }

    /** Redirection vers la fiche modale, onglet « Carnet numérique ». */
    private static String redirectCarnetModalCarnetTab(long eleveId) {
        return "redirect:/carnet-medical?eleveId=" + eleveId + "&tab=carnet#modal-carnet-eleve";
    }

    private static String redirectCarnetModal(long eleveId) {
        return "redirect:/carnet-medical?eleveId=" + eleveId + "#modal-carnet-eleve";
    }

    /**
     * DTO interne pour affichage tableau carnet.
     */
    public static class CarnetRow {

        private Long eleveId;
        private String eleveNomComplet;
        private String numeroParent;
        private String classeNom;
        private String niveauNom;
        private boolean present;
        private String imageUrl;

        public Long getEleveId() { return eleveId; }
        public void setEleveId(Long eleveId) { this.eleveId = eleveId; }

        public String getEleveNomComplet() { return eleveNomComplet; }
        public void setEleveNomComplet(String eleveNomComplet) { this.eleveNomComplet = eleveNomComplet; }

        public String getNumeroParent() { return numeroParent; }
        public void setNumeroParent(String numeroParent) { this.numeroParent = numeroParent; }

        public String getClasseNom() { return classeNom; }
        public void setClasseNom(String classeNom) { this.classeNom = classeNom; }

        public String getNiveauNom() { return niveauNom; }
        public void setNiveauNom(String niveauNom) { this.niveauNom = niveauNom; }

        public boolean isPresent() { return present; }
        public void setPresent(boolean present) { this.present = present; }

        public String getImageUrl() { return imageUrl; }
        public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    }
}