function abrirModalMeta() {
    const modal = document.getElementById('modal-meta');
    if (modal) modal.style.display = 'flex';
}

function fecharModalMeta() {
    const modal = document.getElementById('modal-meta');
    if (modal) modal.style.display = 'none';
}

document.addEventListener('DOMContentLoaded', function() {
    const modal = document.getElementById('modal-meta');
    if (modal) {
        modal.addEventListener('click', function(e) {
            if (e.target === this) {
                fecharModalMeta();
            }
        });
    }
});

document.addEventListener('DOMContentLoaded', function() {
    console.log("GLOBAL.JS CARREGADO - Iniciando dropdown");
    const setaDropdown = document.getElementById("seta-dropdown");
    const dropdownMenu = document.getElementById("dropdown-menu");

    console.log("Seta encontrada:", setaDropdown);
    console.log("Menu encontrado:", dropdownMenu);

    if (setaDropdown && dropdownMenu) {
        setaDropdown.addEventListener("click", function(event) {
            console.log("Clique na seta detectado!");
            event.stopPropagation();
            dropdownMenu.classList.toggle("aberto");
        });

        document.addEventListener("click", function() {
            dropdownMenu.classList.remove("aberto");
        });
    }
});