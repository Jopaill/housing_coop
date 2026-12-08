const createMemberForm = document.getElementById("create-member-form");
const createMemberStatus = document.getElementById("create-member-status");
const createMemberSubmit = document.getElementById("create-member-submit");
const createAdminForm = document.getElementById("create-admin-form");
const createAdminStatus = document.getElementById("create-admin-status");
const createAdminSubmit = document.getElementById("create-admin-submit");
const createResponsibilityForm = document.getElementById("create-responsibility-form");
const responsibilityCommittee = document.getElementById("responsibility-committee");
const createResponsibilityStatus = document.getElementById("create-responsibility-status");
const createResponsibilitySubmit = document.getElementById("create-responsibility-submit");
const committeeMemberSelect = document.getElementById("committee-member-select");
const memberCommitteesStatus = document.getElementById("member-committees-status");
const memberCommitteesPanel = document.getElementById("member-committees-panel");
const memberCommitteesHeading = document.getElementById("member-committees-heading");
const memberCommitteeList = document.getElementById("member-committee-list");
const availableCommitteeSelect = document.getElementById("available-committee-select");
const addMemberCommitteeSubmit = document.getElementById("add-member-committee-submit");
const responsibilityMemberSelect = document.getElementById("responsibility-member-select");
const memberResponsibilitiesStatus = document.getElementById("member-responsibilities-status");
const memberResponsibilitiesPanel = document.getElementById("member-responsibilities-panel");
const memberResponsibilitiesHeading = document.getElementById("member-responsibilities-heading");
const memberResponsibilityList = document.getElementById("member-responsibility-list");
const availableResponsibilitySelect = document.getElementById("available-responsibility-select");
const addMemberResponsibilitySubmit = document.getElementById("add-member-responsibility-submit");
const adminMemberSelect = document.getElementById("admin-member-select");
const memberAdminStatus = document.getElementById("member-admin-status");
const memberAdminPanel = document.getElementById("member-admin-panel");
const memberAdminHeading = document.getElementById("member-admin-heading");
const memberAdminList = document.getElementById("member-admin-list");
const memberAdminAssignmentHelp = document.getElementById("member-admin-assignment-help");
const memberAdminAssignmentPanel = document.getElementById("member-admin-assignment-panel");
const availableAdminSelect = document.getElementById("available-admin-select");
const addMemberAdminSubmit = document.getElementById("add-member-admin-submit");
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

createAdminForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    createAdminStatus.hidden = true;
    createAdminSubmit.disabled = true;

    const formData = new FormData(createAdminForm);
    const admin = {
        adminName: formData.get("adminName")
    };

    try {
        const response = await fetch("/admin/admin-create", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(admin)
        });

        if (!response.ok) {
            createAdminStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de créer un nom d'administrateur."
                : response.status === 400
                    ? "Le nom d'administrateur doit contenir au maximum 15 caractères."
                    : "Impossible de créer le nom d'administrateur. Veuillez réessayer.";
            createAdminStatus.hidden = false;
            return;
        }

        createAdminStatus.textContent = "Le nom d'administrateur a été créé.";
        createAdminStatus.hidden = false;
        createAdminForm.reset();
    } catch {
        createAdminStatus.textContent = "Une erreur de connexion a empêché la création du nom d'administrateur.";
        createAdminStatus.hidden = false;
    } finally {
        createAdminSubmit.disabled = false;
    }
});

const loadCommittees = async () => {
    try {
        const response = await fetch("/admin/committees");
        if (!response.ok) {
            responsibilityCommittee.options[0].textContent = "Impossible de charger les comités.";
            createResponsibilityStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de consulter les comités."
                : "Impossible de charger les comités.";
            createResponsibilityStatus.hidden = false;
            return;
        }

        const committees = await response.json();
        responsibilityCommittee.replaceChildren();

        if (committees.length === 0) {
            responsibilityCommittee.add(new Option("Aucun comité disponible", ""));
            createResponsibilityStatus.textContent = "Aucun comité disponible.";
            createResponsibilityStatus.hidden = false;
            return;
        }

        responsibilityCommittee.add(new Option("Choisir un comité", ""));
        committees.forEach((committee) => {
            responsibilityCommittee.add(new Option(committee.committeeName, committee.committeeName));
        });
        createResponsibilitySubmit.disabled = false;
    } catch {
        responsibilityCommittee.options[0].textContent = "Impossible de charger les comités.";
        createResponsibilityStatus.textContent = "Une erreur de connexion a empêché le chargement des comités.";
        createResponsibilityStatus.hidden = false;
    }
};

createResponsibilityForm.addEventListener("submit", async (event) => {
    event.preventDefault();
    createResponsibilityStatus.hidden = true;
    createResponsibilitySubmit.disabled = true;

    const formData = new FormData(createResponsibilityForm);
    const responsibility = {
        responsibilityName: formData.get("responsibilityName"),
        committeeName: formData.get("committeeName")
    };

    try {
        const response = await fetch("/admin/responsibility-create", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(responsibility)
        });

        if (!response.ok) {
            if (response.status === 403) {
                createResponsibilityStatus.textContent = "Vous n'avez pas l'autorisation de créer une responsabilité.";
            } else if (response.status === 404) {
                createResponsibilityStatus.textContent = "Le comité sélectionné n'existe plus.";
            } else if (response.status === 400) {
                createResponsibilityStatus.textContent = "Le nom de la responsabilité doit contenir au maximum 25 caractères.";
            } else {
                createResponsibilityStatus.textContent = "Impossible de créer la responsabilité. Veuillez réessayer.";
            }
            createResponsibilityStatus.hidden = false;
            return;
        }

        createResponsibilityStatus.textContent = "La responsabilité a été créée.";
        createResponsibilityStatus.hidden = false;
        createResponsibilityForm.reset();
    } catch {
        createResponsibilityStatus.textContent = "Une erreur de connexion a empêché la création de la responsabilité.";
        createResponsibilityStatus.hidden = false;
    } finally {
        createResponsibilitySubmit.disabled = responsibilityCommittee.options.length < 2;
    }
});

loadCommittees();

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

const loadMemberCommittees = async (personId) => {
    memberCommitteesPanel.hidden = true;
    memberCommitteeList.replaceChildren();
    availableCommitteeSelect.replaceChildren(new Option("Chargement des comités...", ""));
    availableCommitteeSelect.disabled = true;
    addMemberCommitteeSubmit.disabled = true;
    memberCommitteesStatus.textContent = "Chargement des comités...";
    memberCommitteesStatus.hidden = false;

    try {
        const response = await fetch(`/admin/person-details?person_id=${encodeURIComponent(personId)}`);
        if (String(committeeMemberSelect.value) !== String(personId)) {
            return;
        }
        if (!response.ok) {
            memberCommitteesStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de consulter ces détails."
                : "Impossible de charger les détails du membre.";
            availableCommitteeSelect.replaceChildren(new Option("Impossible de charger les comités.", ""));
            return;
        }

        const memberDetails = await response.json();
        if (String(committeeMemberSelect.value) !== String(personId)) {
            return;
        }

        memberCommitteesHeading.textContent = `${memberDetails.firstName} ${memberDetails.lastName}`;
        const memberCommittees = memberDetails.committees.filter((committee) => committee.isPartOfCommittee);
        const availableCommittees = memberDetails.committees.filter((committee) => !committee.isPartOfCommittee);

        if (memberCommittees.length === 0) {
            const emptyMessage = document.createElement("li");
            emptyMessage.className = "py-2 text-center";
            emptyMessage.textContent = "Ce membre ne fait partie d'aucun comité.";
            memberCommitteeList.append(emptyMessage);
        }

        memberCommittees.forEach((committee) => {
            const row = document.createElement("li");
            row.className = "flex items-center gap-3 py-2";

            const name = document.createElement("span");
            name.className = "committee-name min-w-0 flex-1";
            name.textContent = committee.committeeName;

            const button = document.createElement("button");
            button.type = "button";
            button.className = "committee-membership-action flex-none rounded-lg border p-2";
            button.dataset.committeeId = committee.committeeId;
            button.dataset.committeeName = committee.committeeName;
            button.setAttribute(
                "aria-label",
                `Retirer ${memberDetails.firstName} ${memberDetails.lastName} du comité ${committee.committeeName}`
            );
            button.title = button.getAttribute("aria-label");
            button.innerHTML = '<svg class="h-6 w-6" viewBox="0 0 24 24" fill="none" stroke="currentColor" aria-hidden="true"><path d="M6 6l12 12M18 6L6 18" stroke-width="2" stroke-linecap="round" /></svg>';

            row.append(name, button);
            memberCommitteeList.append(row);
        });

        availableCommitteeSelect.replaceChildren();
        if (availableCommittees.length === 0) {
            availableCommitteeSelect.add(new Option("Tous les comités sont déjà attribués.", ""));
        } else {
            availableCommitteeSelect.add(new Option("Choisir un comité à ajouter", ""));
            availableCommittees.forEach((committee) => {
                availableCommitteeSelect.add(new Option(committee.committeeName, committee.committeeId));
            });
            availableCommitteeSelect.disabled = false;
        }

        memberCommitteesStatus.hidden = true;
        memberCommitteesPanel.hidden = false;
    } catch {
        if (String(committeeMemberSelect.value) === String(personId)) {
            memberCommitteesStatus.textContent = "Une erreur de connexion a empêché le chargement des comités.";
            availableCommitteeSelect.replaceChildren(new Option("Impossible de charger les comités.", ""));
        }
    }
};

committeeMemberSelect.addEventListener("change", () => {
    if (committeeMemberSelect.value) {
        loadMemberCommittees(committeeMemberSelect.value);
    }
});

availableCommitteeSelect.addEventListener("change", () => {
    addMemberCommitteeSubmit.disabled = !availableCommitteeSelect.value;
});

const updateCommitteeMembership = async (personId, committeeId, committeeName, isAdding, button) => {
    const memberName = committeeMemberSelect.selectedOptions[0].textContent.trim();
    const action = isAdding ? "ajouter" : "retirer";
    const preposition = isAdding ? "au" : "du";

    if (!window.confirm(`Confirmer l'action : ${action} ${memberName} ${preposition} comité ${committeeName} ?`)) {
        return;
    }

    button.disabled = true;
    committeeMemberSelect.disabled = true;
    addMemberCommitteeSubmit.disabled = true;
    memberCommitteesStatus.hidden = true;

    try {
        const response = await fetch(isAdding
            ? "/admin/person-committee-create"
            : "/admin/person-committee-delete", {
            method: isAdding ? "POST" : "DELETE",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ personId, committeeId })
        });

        if (!response.ok) {
            memberCommitteesStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de modifier les comités."
                : "Impossible de modifier l'appartenance au comité. Veuillez réessayer.";
            memberCommitteesStatus.hidden = false;
            return;
        }

        await loadMemberCommittees(personId);
    } catch {
        memberCommitteesStatus.textContent = "Une erreur de connexion a empêché la modification du comité.";
        memberCommitteesStatus.hidden = false;
    } finally {
        button.disabled = false;
        committeeMemberSelect.disabled = false;
        addMemberCommitteeSubmit.disabled = !availableCommitteeSelect.value;
    }
};

memberCommitteeList.addEventListener("click", async (event) => {
    const button = event.target.closest(".committee-membership-action");
    if (!(button instanceof HTMLButtonElement)) {
        return;
    }

    const personId = Number(committeeMemberSelect.value);
    const committeeId = Number(button.dataset.committeeId);
    await updateCommitteeMembership(personId, committeeId, button.dataset.committeeName, false, button);
});

addMemberCommitteeSubmit.addEventListener("click", async () => {
    if (!availableCommitteeSelect.value || !committeeMemberSelect.value) {
        return;
    }

    const selectedCommittee = availableCommitteeSelect.selectedOptions[0];
    await updateCommitteeMembership(
        Number(committeeMemberSelect.value),
        Number(availableCommitteeSelect.value),
        selectedCommittee.textContent.trim(),
        true,
        addMemberCommitteeSubmit);
});

const loadMemberResponsibilities = async (personId) => {
    memberResponsibilitiesPanel.hidden = true;
    memberResponsibilityList.replaceChildren();
    availableResponsibilitySelect.replaceChildren(new Option("Chargement des responsabilités...", ""));
    availableResponsibilitySelect.disabled = true;
    addMemberResponsibilitySubmit.disabled = true;
    memberResponsibilitiesStatus.textContent = "Chargement des responsabilités...";
    memberResponsibilitiesStatus.hidden = false;

    try {
        const response = await fetch(`/admin/person-details?person_id=${encodeURIComponent(personId)}`);
        if (String(responsibilityMemberSelect.value) !== String(personId)) {
            return;
        }
        if (!response.ok) {
            memberResponsibilitiesStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de consulter ces détails."
                : "Impossible de charger les détails du membre.";
            availableResponsibilitySelect.replaceChildren(new Option("Impossible de charger les responsabilités.", ""));
            return;
        }

        const memberDetails = await response.json();
        if (String(responsibilityMemberSelect.value) !== String(personId)) {
            return;
        }

        memberResponsibilitiesHeading.textContent = `${memberDetails.firstName} ${memberDetails.lastName}`;
        const memberResponsibilities = memberDetails.responsibilities.filter((responsibility) => responsibility.hasResponsibility);
        const availableResponsibilities = memberDetails.responsibilities.filter((responsibility) => !responsibility.hasResponsibility);

        if (memberResponsibilities.length === 0) {
            const emptyMessage = document.createElement("li");
            emptyMessage.className = "py-2 text-center";
            emptyMessage.textContent = "Ce membre n'a aucune responsabilité.";
            memberResponsibilityList.append(emptyMessage);
        }

        memberResponsibilities.forEach((responsibility) => {
            const row = document.createElement("li");
            row.className = "flex items-center gap-3 py-2";

            const responsibilityLabel = `(${responsibility.committeeName}) ${responsibility.responsibilityName}`;
            const name = document.createElement("span");
            name.className = "min-w-0 flex-1";
            name.textContent = responsibilityLabel;

            const button = document.createElement("button");
            button.type = "button";
            button.className = "responsibility-membership-action flex-none rounded-lg border p-2";
            button.dataset.responsibilityId = responsibility.responsibilityId;
            button.dataset.responsibilityName = responsibilityLabel;
            button.setAttribute(
                "aria-label",
                `Retirer ${memberDetails.firstName} ${memberDetails.lastName} de la responsabilité ${responsibilityLabel}`
            );
            button.title = button.getAttribute("aria-label");
            button.innerHTML = '<svg class="h-6 w-6" viewBox="0 0 24 24" fill="none" stroke="currentColor" aria-hidden="true"><path d="M6 6l12 12M18 6L6 18" stroke-width="2" stroke-linecap="round" /></svg>';

            row.append(name, button);
            memberResponsibilityList.append(row);
        });

        availableResponsibilitySelect.replaceChildren();
        if (availableResponsibilities.length === 0) {
            availableResponsibilitySelect.add(new Option("Toutes les responsabilités sont déjà attribuées.", ""));
        } else {
            availableResponsibilitySelect.add(new Option("Choisir une responsabilité à ajouter", ""));
            availableResponsibilities.forEach((responsibility) => {
                const responsibilityLabel = `(${responsibility.committeeName}) ${responsibility.responsibilityName}`;
                availableResponsibilitySelect.add(new Option(
                    responsibilityLabel,
                    responsibility.responsibilityId
                ));
            });
            availableResponsibilitySelect.disabled = false;
        }

        memberResponsibilitiesStatus.hidden = true;
        memberResponsibilitiesPanel.hidden = false;
    } catch {
        if (String(responsibilityMemberSelect.value) === String(personId)) {
            memberResponsibilitiesStatus.textContent = "Une erreur de connexion a empêché le chargement des responsabilités.";
            availableResponsibilitySelect.replaceChildren(new Option("Impossible de charger les responsabilités.", ""));
        }
    }
};

responsibilityMemberSelect.addEventListener("change", () => {
    if (responsibilityMemberSelect.value) {
        loadMemberResponsibilities(responsibilityMemberSelect.value);
    }
});

availableResponsibilitySelect.addEventListener("change", () => {
    addMemberResponsibilitySubmit.disabled = !availableResponsibilitySelect.value;
});

const updateResponsibilityMembership = async (personId, responsibilityId, responsibilityName, isAdding, button) => {
    const memberName = responsibilityMemberSelect.selectedOptions[0].textContent.trim();
    const action = isAdding ? "ajouter" : "retirer";
    const preposition = isAdding ? "à" : "de";

    if (!window.confirm(`Confirmer l'action : ${action} ${memberName} ${preposition} la responsabilité ${responsibilityName} ?`)) {
        return;
    }

    button.disabled = true;
    responsibilityMemberSelect.disabled = true;
    addMemberResponsibilitySubmit.disabled = true;
    memberResponsibilitiesStatus.hidden = true;

    try {
        const response = await fetch(isAdding
            ? "/admin/person-responsibility-create"
            : "/admin/person-responsibility-delete", {
            method: isAdding ? "POST" : "DELETE",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ personId, responsibilityId })
        });

        if (!response.ok) {
            memberResponsibilitiesStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de modifier les responsabilités."
                : "Impossible de modifier la responsabilité. Veuillez réessayer.";
            memberResponsibilitiesStatus.hidden = false;
            return;
        }

        await loadMemberResponsibilities(personId);
    } catch {
        memberResponsibilitiesStatus.textContent = "Une erreur de connexion a empêché la modification de la responsabilité.";
        memberResponsibilitiesStatus.hidden = false;
    } finally {
        button.disabled = false;
        responsibilityMemberSelect.disabled = false;
        addMemberResponsibilitySubmit.disabled = !availableResponsibilitySelect.value;
    }
};

memberResponsibilityList.addEventListener("click", async (event) => {
    const button = event.target.closest(".responsibility-membership-action");
    if (!(button instanceof HTMLButtonElement)) {
        return;
    }

    await updateResponsibilityMembership(
        Number(responsibilityMemberSelect.value),
        Number(button.dataset.responsibilityId),
        button.dataset.responsibilityName,
        false,
        button
    );
});

addMemberResponsibilitySubmit.addEventListener("click", async () => {
    if (!availableResponsibilitySelect.value || !responsibilityMemberSelect.value) {
        return;
    }

    const selectedResponsibility = availableResponsibilitySelect.selectedOptions[0];
    await updateResponsibilityMembership(
        Number(responsibilityMemberSelect.value),
        Number(availableResponsibilitySelect.value),
        selectedResponsibility.textContent.trim(),
        true,
        addMemberResponsibilitySubmit
    );
});

const renderMemberAdmin = () => {
    const selectedOption = adminMemberSelect.selectedOptions[0];
    memberAdminPanel.hidden = true;
    memberAdminAssignmentPanel.hidden = true;
    memberAdminAssignmentHelp.hidden = true;
    memberAdminStatus.hidden = true;
    memberAdminList.replaceChildren();
    availableAdminSelect.value = "";
    availableAdminSelect.disabled = availableAdminSelect.options.length <= 1;
    addMemberAdminSubmit.disabled = true;

    if (!adminMemberSelect.value || !selectedOption) {
        return;
    }

    memberAdminHeading.textContent = selectedOption.textContent.trim();
    const adminId = selectedOption.dataset.adminId;
    const adminName = selectedOption.dataset.adminName;

    if (!adminId || !adminName) {
        const row = document.createElement("li");
        row.className = "py-2 text-center";
        row.textContent = "Ce membre n'est pas administrateur.";
        memberAdminList.append(row);
        memberAdminPanel.hidden = false;
        memberAdminAssignmentPanel.hidden = false;
        return;
    }

    memberAdminAssignmentHelp.hidden = false;
    const row = document.createElement("li");
    row.className = "flex items-center gap-3 py-2";

    const name = document.createElement("span");
    name.className = "min-w-0 flex-1";
    name.textContent = adminName;

    const button = document.createElement("button");
    button.type = "button";
    button.className = "member-admin-remove flex-none rounded-lg border p-2";
    button.dataset.adminId = adminId;
    button.setAttribute("aria-label", `Retirer le rôle ${adminName} de ${selectedOption.textContent.trim()}`);
    button.title = button.getAttribute("aria-label");
    button.innerHTML = '<svg class="h-6 w-6" viewBox="0 0 24 24" fill="none" stroke="currentColor" aria-hidden="true"><path d="M6 6l12 12M18 6L6 18" stroke-width="2" stroke-linecap="round" /></svg>';

    row.append(name, button);
    memberAdminList.append(row);
    memberAdminPanel.hidden = false;
};

adminMemberSelect.addEventListener("change", renderMemberAdmin);

availableAdminSelect.addEventListener("change", () => {
    addMemberAdminSubmit.disabled = !availableAdminSelect.value;
});

addMemberAdminSubmit.addEventListener("click", async () => {
    if (!adminMemberSelect.value || !availableAdminSelect.value) {
        return;
    }

    const selectedMember = adminMemberSelect.selectedOptions[0];
    const selectedAdmin = availableAdminSelect.selectedOptions[0];
    const personId = Number(adminMemberSelect.value);
    const adminId = Number(availableAdminSelect.value);

    addMemberAdminSubmit.disabled = true;
    availableAdminSelect.disabled = true;
    adminMemberSelect.disabled = true;
    memberAdminStatus.hidden = true;

    try {
        const response = await fetch("/admin/admin-person-create", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ personId, adminId })
        });

        if (!response.ok) {
            memberAdminStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de modifier les administrateurs."
                : "Impossible d'ajouter le titre d'administrateur. Veuillez réessayer.";
            memberAdminStatus.hidden = false;
            return;
        }

        selectedMember.dataset.adminId = String(adminId);
        selectedMember.dataset.adminName = selectedAdmin.textContent.trim();
        renderMemberAdmin();
        memberAdminStatus.textContent = "Le titre d'administrateur a été ajouté.";
        memberAdminStatus.hidden = false;
    } catch {
        memberAdminStatus.textContent = "Une erreur de connexion a empêché l'ajout du titre d'administrateur.";
        memberAdminStatus.hidden = false;
    } finally {
        adminMemberSelect.disabled = false;
        availableAdminSelect.disabled = Boolean(adminMemberSelect.selectedOptions[0].dataset.adminId)
            || availableAdminSelect.options.length <= 1;
        addMemberAdminSubmit.disabled = availableAdminSelect.disabled || !availableAdminSelect.value;
    }
});

memberAdminList.addEventListener("click", async (event) => {
    const button = event.target.closest(".member-admin-remove");
    if (!(button instanceof HTMLButtonElement)) {
        return;
    }

    const selectedOption = adminMemberSelect.selectedOptions[0];
    const personId = Number(adminMemberSelect.value);
    const adminId = Number(button.dataset.adminId);
    const memberName = selectedOption.textContent.trim();
    const adminName = selectedOption.dataset.adminName;

    if (!window.confirm(`Confirmer le retrait du rôle d'administrateur « ${adminName} » de ${memberName} ?`)) {
        return;
    }

    button.disabled = true;
    adminMemberSelect.disabled = true;
    memberAdminStatus.hidden = true;

    try {
        const response = await fetch("/admin/admin-person-delete", {
            method: "DELETE",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ personId, adminId })
        });

        if (!response.ok) {
            memberAdminStatus.textContent = response.status === 403
                ? "Vous n'avez pas l'autorisation de modifier les administrateurs."
                : response.status === 404
                    ? "Ce rôle d'administrateur n'est plus attribué à ce membre."
                    : "Impossible de retirer le rôle d'administrateur. Veuillez réessayer.";
            memberAdminStatus.hidden = false;
            return;
        }

        selectedOption.dataset.adminId = "";
        selectedOption.dataset.adminName = "";
        renderMemberAdmin();
        memberAdminStatus.textContent = "Le rôle d'administrateur a été retiré.";
        memberAdminStatus.hidden = false;
    } catch {
        memberAdminStatus.textContent = "Une erreur de connexion a empêché le retrait du rôle d'administrateur.";
        memberAdminStatus.hidden = false;
    } finally {
        adminMemberSelect.disabled = false;
    }
});
