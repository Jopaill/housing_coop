const createMemberForm = document.getElementById("create-member-form");
const createMemberStatus = document.getElementById("create-member-status");
const createMemberSubmit = document.getElementById("create-member-submit");
const moveMemberList = document.getElementById("move-member-list");
const moveMemberStatus = document.getElementById("move-member-status");
const moveMemberEmpty = document.getElementById("move-member-empty");
const emptyApartmentList = document.getElementById("empty-apartment-list");
const moveIntoApartmentDialog = document.getElementById("move-into-apartment-dialog");
const moveIntoApartmentForm = document.getElementById("move-into-apartment-form");
const moveIntoApartmentMember = document.getElementById("move-into-apartment-member");
const moveIntoApartmentAddress = document.getElementById("move-into-apartment-address");
const moveIntoApartmentDialogStatus = document.getElementById("move-into-apartment-dialog-status");
const moveIntoApartmentSubmit = document.getElementById("move-into-apartment-submit");
const moveIntoApartmentCancel = document.getElementById("move-into-apartment-cancel");
let selectedApartmentId = null;
let selectedApartmentCivicNumber = null;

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

emptyApartmentList.addEventListener("click", (event) => {
    const button = event.target.closest(".select-member-for-apartment");
    if (!(button instanceof HTMLButtonElement)) {
        return;
    }

    const row = button.closest("[data-empty-apartment-row]");
    if (!(row instanceof HTMLTableRowElement)) {
        return;
    }

    selectedApartmentId = Number(row.dataset.apartmentId);
    selectedApartmentCivicNumber = row.dataset.civicNumber;
    moveIntoApartmentAddress.textContent = selectedApartmentCivicNumber;
    moveIntoApartmentMember.selectedIndex = 0;
    moveIntoApartmentDialogStatus.hidden = true;
    moveIntoApartmentDialog.showModal();
});

moveIntoApartmentCancel.addEventListener("click", () => moveIntoApartmentDialog.close());

moveIntoApartmentForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    const selectedOption = moveIntoApartmentMember.selectedOptions[0];
    const personId = Number(moveIntoApartmentMember.value);
    const memberName = selectedOption.textContent.trim();

    if (!window.confirm(`Confirmer l'emménagement de ${memberName} à l'adresse ${selectedApartmentCivicNumber} ?`)) {
        return;
    }

    moveIntoApartmentDialogStatus.hidden = true;
    moveIntoApartmentSubmit.disabled = true;

    try {
        const response = await fetch("/admin/person-apartment-create", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ personId, apartmentId: selectedApartmentId })
        });

        if (!response.ok) {
            moveIntoApartmentDialogStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation d'effectuer cet emménagement."
                : "Impossible d'effectuer cet emménagement. Veuillez réessayer.";
            moveIntoApartmentDialogStatus.hidden = false;
            return;
        }

        window.location.reload();
    } catch {
        moveIntoApartmentDialogStatus.textContent = "Une erreur de connexion a empêché l'emménagement.";
        moveIntoApartmentDialogStatus.hidden = false;
    } finally {
        moveIntoApartmentSubmit.disabled = false;
    }
});
