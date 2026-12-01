const createMemberForm = document.getElementById("create-member-form");
const createMemberStatus = document.getElementById("create-member-status");
const createMemberSubmit = document.getElementById("create-member-submit");

createMemberForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    createMemberStatus.hidden = true;
    createMemberSubmit.disabled = true;

    const formData = new FormData(createMemberForm);
    const member = {
        username: formData.get("username"),
        firstName: formData.get("firstName"),
        lastName: formData.get("lastName"),
        phone: formData.get("phone")
    };

    try {
        const response = await fetch("/admin/person-create", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(member)
        });

        if (!response.ok) {
            createMemberStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de créer un membre."
                : "Impossible de créer le membre. Veuillez réessayer.";
            createMemberStatus.hidden = false;
            return;
        }

        createMemberStatus.textContent = "Le membre a été créé.";
        createMemberStatus.hidden = false;
        createMemberForm.reset();
    } catch {
        createMemberStatus.textContent = "Une erreur de connexion a empêché la création du membre.";
        createMemberStatus.hidden = false;
    } finally {
        createMemberSubmit.disabled = false;
    }
});
