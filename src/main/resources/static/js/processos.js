document.addEventListener('DOMContentLoaded', function() { //Esse trecho, eu estou garantindo que os elementos existam antes de manipulá-los com o java script! E um adendo, quando adicionamos um evento de lista, sempre vamos precisar uma function, como segundo parametro.
    console.log('processos.js carregado!'); // Para debug


    //Esse trecho do código, eu estou simplesmente definindo a quantidade  itens por pagina.
    const selectItens = document.getElementById("select-itens-por-pagina");
    if (selectItens) {
        selectItens.addEventListener("change", function() { //O change nesse trecho, ele está como um evento que só muda, se o usuário escolher a quantidade de itens por página.
            const url = new URL(window.location.href); //Esse trecho, eu estou pegando a url da pagina completa. Ou melhor dizendo, ele esta devolvendo a URL como string.
            url.searchParams.set('itensPorPagina', this.value); //Nesse trecho,eu estou escolhendo quantos itens eu quero por pagina como foi definido no html.
            url.searchParams.set('pagina', '1'); //E nesse trecho eu estou definindo um padrão, que caso o usuário coloque 20 paginas, algumas paginas podem nem existir mais.
            window.location.href = url.toString(); //Aqui, eu estou recarregando a pagina, caso o usuário troque algum parametro.
        });
    }

    const campoBusca = document.getElementById("campoBusca");
    if(campoBusca){
        let timerBusca = null;

        campoBusca.addEventListener("input", function (){
            clearTimeout(timerBusca);

            timerBusca = setTimeout(() => {
                const url = new URL(window.location.href);
                const valor = this.value.trim();

                if(valor){
                    url.searchParams.set("busca", valor);
                }else{
                    url.searchParams.delete("busca");
                }

                url.searchParams.set("pagina", "1");
                window.location.href = url.toString();
            }, 500);
        });
    }

    function fecharTodosMenus(){
        document.querySelectorAll(".dropdown-acoes").forEach(menu =>{
            menu.classList.remove('aberto');
        });
    }

    window.toggleMenuAcoes = function (elemento){
        const menu = elemento.nextElementSibling;
        const estaAberto = menu.classList.contains("aberto");
        fecharTodosMenus();

        if(!estaAberto){
            menu.classList.add("aberto");
        }

    };

    document.querySelectorAll('.link-excluir').forEach(link => {
        link.addEventListener('click', function(event) {
            event.preventDefault();
            const id = this.getAttribute('data-id');
            if (confirm('Tem certeza que deseja excluir este processo?')) {
                window.location.href = '/processos/excluir/' + id;
            }
        });
    });


    document.addEventListener("click", function (event){
        if(!event.target.closest(".menu-acoes")){
            fecharTodosMenus();
        }
    })

    const filtroStatus = document.getElementById("filtro-status");
    if(filtroStatus){
        filtroStatus.addEventListener("change", function (){
            const status = this.value;
            const url= new URL(window.location.href);

            if (status){
                url.searchParams.set("status", status);
            } else{
                url.searchParams.delete("status");
            }

            url.searchParams.set("pagina", "1");

            window.location.href = url.toString();
        })
    }

    const filtroArea = document.getElementById("filtro-area");
    if (filtroArea) {
        filtroArea.addEventListener("change", function () {
            const assunto = this.value;
            const url = new URL(window.location.href);

            if (assunto) {
                url.searchParams.set("assunto", assunto);
            } else {
                url.searchParams.delete("assunto");
            }

            url.searchParams.set("pagina", "1");
            window.location.href = url.toString();
        });
    }

    const filtroResponsavel = document.getElementById("filtro-responsavel");
    if (filtroResponsavel) {
        filtroResponsavel.addEventListener("change", function () {
            const responsavel = this.value;
            const url = new URL(window.location.href);

            if (responsavel) {
                url.searchParams.set("responsavel", responsavel);
            } else {
                url.searchParams.delete("responsavel");
            }

            url.searchParams.set("pagina", "1");
            window.location.href = url.toString();
        });
    }

    const filtroData = document.getElementById("filtro-data");
    if (filtroData) {
        filtroData.addEventListener("change", function () {
            const data = this.value;
            const url = new URL(window.location.href);

            if (data) {
                url.searchParams.set("data", data);
            } else {
                url.searchParams.delete("data");
            }

            url.searchParams.set("pagina", "1");
            window.location.href = url.toString();
        });
    }
});


