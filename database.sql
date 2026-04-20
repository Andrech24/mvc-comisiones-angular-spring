create table if not exists vendedor (
  id bigserial primary key,
  nombre text not null
);

create table if not exists venta (
  id bigserial primary key,
  vendedor_id bigint not null references vendedor(id),
  monto numeric(10,2) not null,
  fecha_venta date not null
);

create table if not exists regla (
  id bigserial primary key,
  monto_minimo numeric(10,2) not null,
  porcentaje numeric(5,4) not null
);

insert into vendedor (nombre) values
('Jhon'),
('María'),
('Carlos');

insert into regla (monto_minimo, porcentaje) values
(500, 0.04),
(800, 0.06),
(1000, 0.08);

insert into venta (vendedor_id, monto, fecha_venta) values
(1, 300, '2025-06-01'),
(1, 900, '2025-06-10'),
(2, 1200, '2025-06-12'),
(3, 450, '2025-06-14'),
(2, 850, '2025-06-20'),
(3, 1500, '2025-06-25');
