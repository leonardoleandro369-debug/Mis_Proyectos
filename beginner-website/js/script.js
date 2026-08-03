document.addEventListener('DOMContentLoaded', ()=>{
  const form = document.getElementById('addForm');
  const input = document.getElementById('itemInput');
  const list = document.getElementById('items');
  form.addEventListener('submit', e=>{
    e.preventDefault();
    const text = input.value.trim();
    if(!text) return;
    const li = document.createElement('li');
    const span = document.createElement('span');
    span.textContent = text;
    const btn = document.createElement('button');
    btn.textContent = 'Remove';
    btn.className = 'remove';
    btn.addEventListener('click', ()=> li.remove());
    li.appendChild(span);
    li.appendChild(btn);
    list.appendChild(li);
    input.value = '';
    input.focus();
  });

  const themeToggle = document.getElementById('themeToggle');
  themeToggle.addEventListener('click', ()=>{
    const current = document.documentElement.getAttribute('data-theme');
    document.documentElement.setAttribute('data-theme', current === 'dark' ? '' : 'dark');
  });
});
