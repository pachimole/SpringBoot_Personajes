const contenedorCartas= document.getElementById("container-card")
const url="http://localhost:8080/personajes"
//console.log(contenedorCartas);


window.addEventListener('load', ()=>{
    listarPersonajes()
})


function listarPersonajes() {

    settings={
        method:'GET',
      //  headers:{'Content-Type':'application/json' }
    }
    fetch(url, settings )
    .then(response => {if( ! response.ok ){
    throw new Error("error")
    }
     return response.json()
    })
    .then( personajes => renderizar(personajes) )
    .catch(error => console.log(error)  );


}


function renderizar(personajesGet) {
    let lista=[]
    personajesGet.forEach(personaje => {
         let templateString= `<div class=“card” > <h4>${personaje.nombre }</h4>
         <p> ${personaje.rol} </p> </div>`
         lista.push(templateString)
        }
);
      contenedorCartas.innerHTML = lista
}