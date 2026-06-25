package tn.educanet.evenement.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PmvcUser {

	private String login;
	private String password;
	private String extrainfo;
	private String validity;
	private String organizationName;
	private long idUser;
	private String firstName;
	private String lastName;
	private boolean isagreepw;
	private String limitorganization;
	private String smsnbr;
	private long idorganization;
	private String headerorg;
	private byte[] organizationPhoto;
	private String telorg;
	private String fradresseecole;
	private String matriculefiscal;
	private String nomcarnet;
	private String typegerationetatique;
	private String typegerationprive;
	private HashMap<String, Integer> hashView = new HashMap<>();

	private int observation;
	private int excercice;
	private int note;
	private int punition;
	private int discipline;
	private int messagerie;

	private boolean guardian;
	private boolean student;
	private boolean admin;
	private boolean assistant;
	private boolean teacher;

	private int totalChild;
	private List<String> listGuardian = new ArrayList<>();
	private List<PmvcStudent> listStudents = new ArrayList<>();
	private byte[] photo;
	private String email;

	private PmvcStudent studentProfile;
	private PmvcTeacher teacherProfile;

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getExtrainfo() {
		return extrainfo;
	}

	public void setExtrainfo(String extrainfo) {
		this.extrainfo = extrainfo;
	}

	public String getValidity() {
		return validity;
	}

	public void setValidity(String validity) {
		this.validity = validity;
	}

	public String getOrganizationName() {
		return organizationName;
	}

	public void setOrganizationName(String organizationName) {
		this.organizationName = organizationName;
	}

	public long getIdUser() {
		return idUser;
	}

	public void setIdUser(long idUser) {
		this.idUser = idUser;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public boolean isIsagreepw() {
		return isagreepw;
	}

	public boolean getIsagreepw() {
		return isagreepw;
	}

	public void setIsagreepw(boolean isagreepw) {
		this.isagreepw = isagreepw;
	}

	public String getLimitorganization() {
		return limitorganization;
	}

	public void setLimitorganization(String limitorganization) {
		this.limitorganization = limitorganization;
	}

	public String getSmsnbr() {
		return smsnbr;
	}

	public void setSmsnbr(String smsnbr) {
		this.smsnbr = smsnbr;
	}

	public long getIdorganization() {
		return idorganization;
	}

	public void setIdorganization(long idorganization) {
		this.idorganization = idorganization;
	}

	public String getHeaderorg() {
		return headerorg;
	}

	public void setHeaderorg(String headerorg) {
		this.headerorg = headerorg;
	}

	public byte[] getOrganizationPhoto() {
		return organizationPhoto;
	}

	public void setOrganizationPhoto(byte[] organizationPhoto) {
		this.organizationPhoto = organizationPhoto;
	}

	public String getTelorg() {
		return telorg;
	}

	public void setTelorg(String telorg) {
		this.telorg = telorg;
	}

	public String getFradresseecole() {
		return fradresseecole;
	}

	public void setFradresseecole(String fradresseecole) {
		this.fradresseecole = fradresseecole;
	}

	public String getMatriculefiscal() {
		return matriculefiscal;
	}

	public void setMatriculefiscal(String matriculefiscal) {
		this.matriculefiscal = matriculefiscal;
	}

	public String getNomcarnet() {
		return nomcarnet;
	}

	public void setNomcarnet(String nomcarnet) {
		this.nomcarnet = nomcarnet;
	}

	public String getTypegerationetatique() {
		return typegerationetatique;
	}

	public void setTypegerationetatique(String typegerationetatique) {
		this.typegerationetatique = typegerationetatique;
	}

	public String getTypegerationprive() {
		return typegerationprive;
	}

	public void setTypegerationprive(String typegerationprive) {
		this.typegerationprive = typegerationprive;
	}

	public HashMap<String, Integer> getHashView() {
		return hashView;
	}

	public void setHashView(HashMap<String, Integer> hashView) {
		this.hashView = hashView;
	}

	public int getObservation() {
		return observation;
	}

	public void setObservation(int observation) {
		this.observation = observation;
	}

	public int getExcercice() {
		return excercice;
	}

	public void setExcercice(int excercice) {
		this.excercice = excercice;
	}

	public int getNote() {
		return note;
	}

	public void setNote(int note) {
		this.note = note;
	}

	public int getPunition() {
		return punition;
	}

	public void setPunition(int punition) {
		this.punition = punition;
	}

	public int getDiscipline() {
		return discipline;
	}

	public void setDiscipline(int discipline) {
		this.discipline = discipline;
	}

	public int getMessagerie() {
		return messagerie;
	}

	public void setMessagerie(int messagerie) {
		this.messagerie = messagerie;
	}

	public boolean isGuardian() {
		return guardian;
	}

	public void setGuardian(boolean guardian) {
		this.guardian = guardian;
	}

	public boolean isStudent() {
		return student;
	}

	public void setStudent(boolean student) {
		this.student = student;
	}

	public boolean isAdmin() {
		return admin;
	}

	public void setAdmin(boolean admin) {
		this.admin = admin;
	}

	public boolean isAssistant() {
		return assistant;
	}

	public void setAssistant(boolean assistant) {
		this.assistant = assistant;
	}

	public boolean isTeacher() {
		return teacher;
	}

	public void setTeacher(boolean teacher) {
		this.teacher = teacher;
	}

	public int getTotalChild() {
		return totalChild;
	}

	public void setTotalChild(int totalChild) {
		this.totalChild = totalChild;
	}

	public List<String> getListGuardian() {
		return listGuardian;
	}

	public void setListGuardian(List<String> listGuardian) {
		this.listGuardian = listGuardian;
	}

	public List<PmvcStudent> getListStudents() {
		return listStudents;
	}

	public void setListStudents(List<PmvcStudent> listStudents) {
		this.listStudents = listStudents;
	}

	public byte[] getPhoto() {
		return photo;
	}

	public void setPhoto(byte[] photo) {
		this.photo = photo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public PmvcStudent getStudentProfile() {
		return studentProfile;
	}

	public void setStudentProfile(PmvcStudent studentProfile) {
		this.studentProfile = studentProfile;
	}

	public PmvcTeacher getTeacherProfile() {
		return teacherProfile;
	}

	public void setTeacherProfile(PmvcTeacher teacherProfile) {
		this.teacherProfile = teacherProfile;
	}
}
