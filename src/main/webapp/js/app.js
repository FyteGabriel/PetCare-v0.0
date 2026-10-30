"use strict";
document.addEventListener("DOMContentLoaded",()=>{
 const search=document.querySelector("[data-search]");
 if(search){const normalize=s=>s.normalize("NFD").replace(/[\u0300-\u036f]/g,"").toLowerCase();search.addEventListener("input",()=>{
  const rows=Array.from(document.querySelectorAll("[data-record]"));let visible=0;
  rows.forEach(row=>{row.hidden=!normalize(row.textContent).includes(normalize(search.value));if(!row.hidden)visible++;});
  document.querySelector("[data-search-status]").textContent=rows.length?`${visible} de ${rows.length} registros` : "Sin registros";
 });search.dispatchEvent(new Event("input"));}
 document.querySelectorAll("form").forEach(form=>{
  const missing=Array.from(form.querySelectorAll("select[required]")).filter(s=>!Array.from(s.options).some(o=>o.value&&!o.disabled));
  if(missing.length){const note=document.createElement("p");note.className="alert alert-secondary";note.textContent="Registra primero las opciones activas necesarias en los módulos correspondientes.";form.prepend(note);form.querySelectorAll('button[type="submit"]').forEach(b=>b.disabled=true);}
 });
 const contact=document.querySelector("[data-contact-demo]");if(contact)contact.addEventListener("submit",event=>{event.preventDefault();document.querySelector("[data-contact-status]").textContent="Formulario de demostración. El mensaje no fue enviado.";});
});
