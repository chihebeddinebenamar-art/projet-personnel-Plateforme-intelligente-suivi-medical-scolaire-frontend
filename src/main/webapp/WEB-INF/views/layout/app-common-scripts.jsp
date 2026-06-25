<%@ page isELIgnored="false"%>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
(function () {
  function wireDeleteConfirmations() {
    var forms = document.querySelectorAll("form.js-confirm-delete");
    for (var i = 0; i < forms.length; i++) {
      var form = forms[i];
      if (form.getAttribute("data-confirm-bound") === "true") {
        continue;
      }
      form.setAttribute("data-confirm-bound", "true");
      form.addEventListener("submit", function (event) {
        var message = this.getAttribute("data-confirm-message");
        if (!message) {
          message = "Voulez-vous vraiment supprimer cet element ?";
        }
        if (!window.confirm(message)) {
          event.preventDefault();
        }
      });
    }
  }

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", wireDeleteConfirmations);
  } else {
    wireDeleteConfirmations();
  }
})();
</script>
