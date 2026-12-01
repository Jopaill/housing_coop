const createMemberForm = document.getElementById("create-member-form");
const createMemberStatus = document.getElementById("create-member-status");
const createMemberSubmit = document.getElementById("create-member-submit");
const moveMemberList = document.getElementById("move-member-list");
const moveMemberStatus = document.getElementById("move-member-status");
const moveMemberEmpty = document.getElementById("move-member-empty");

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

const updateMoveMemberEmptyState = () => {
    moveMemberEmpty.hidden = moveMemberList.querySelector("[data-move-member-row]") !== null;
};

moveMemberList.addEventListener("click", async (event) => {
    const button = event.target.closest(".move-member-button");
    if (!(button instanceof HTMLButtonElement)) {
        return;
    }

    const row = button.closest("[data-move-member-row]");
    if (!(row instanceof HTMLTableRowElement)) {
        return;
    }

    const name = row.cells[1].textContent.trim();
    const civicNumber = row.cells[0].textContent.trim();
    if (!window.confirm(`Confirmer le déménagement de ${name} à l'adresse ${civicNumber} ?`)) {
        return;
    }

    moveMemberStatus.hidden = true;
    button.disabled = true;

    try {
        const response = await fetch("/admin/person-apartment-delete", {
            method: "DELETE",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({
                personId: Number(row.dataset.personId),
                apartmentId: Number(row.dataset.apartmentId)
            })
        });

        if (!response.ok) {
            moveMemberStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation d'effectuer ce déménagement."
                : "Impossible d'effectuer le déménagement. Veuillez réessayer.";
            moveMemberStatus.hidden = false;
            return;
        }

        window.location.reload();
    } catch {
        moveMemberStatus.textContent = "Une erreur de connexion a empêché le déménagement.";
        moveMemberStatus.hidden = false;
    } finally {
        button.disabled = false;
    }
});

updateMoveMemberEmptyState();
