export interface Socio {
  id: number;
  numeroSocio: string;
  tipoDocumento: 'CEDULA' | 'PASAPORTE' | 'RUC';
  numeroDocumento: string;
  nombres: string;
  apellidos: string;
  fechaNacimiento?: string;
  email?: string;
  telefono?: string;
  direccion?: string;
  ciudad?: string;
  estado: 'ACTIVO' | 'INACTIVO' | 'SUSPENDIDO' | 'FALLECIDO';
  createdAt: string;
}

export interface Poliza {
  id: number;
  numeroPoliza: string;
  socioId: number;
  nombreSocio: string;
  tipoPoliza: 'VIDA' | 'SALUD' | 'ACCIDENTES' | 'GASTOS_MEDICOS' | 'FUNERARIA';
  descripcion?: string;
  sumaAsegurada: number;
  primaMensual: number;
  fechaInicio: string;
  fechaFin?: string;
  estado: 'VIGENTE' | 'VENCIDA' | 'CANCELADA' | 'SUSPENDIDA';
  createdAt: string;
}

export interface Siniestro {
  id: number;
  numeroSiniestro: string;
  polizaId: number;
  numeroPoliza: string;
  nombreSocio: string;
  tipoSiniestro: 'MUERTE' | 'ENFERMEDAD' | 'ACCIDENTE' | 'INVALIDEZ' | 'HOSPITALIZACION';
  fechaOcurrencia: string;
  fechaDenuncia: string;
  descripcion: string;
  montoReclamado?: number;
  montoAprobado?: number;
  estado: 'PENDIENTE' | 'EN_REVISION' | 'APROBADO' | 'RECHAZADO' | 'PAGADO';
  observaciones?: string;
  createdAt: string;
}

export interface Pago {
  id: number;
  numeroRecibo: string;
  polizaId: number;
  numeroPoliza: string;
  nombreSocio: string;
  monto: number;
  fechaPago: string;
  fechaVencimiento?: string;
  metodoPago: 'EFECTIVO' | 'TRANSFERENCIA' | 'TARJETA_CREDITO' | 'TARJETA_DEBITO' | 'DEBITO_AUTOMATICO';
  estado: 'PENDIENTE' | 'PAGADO' | 'VENCIDO' | 'ANULADO';
  referencia?: string;
  createdAt: string;
}

export interface Dashboard {
  totalSocios: number;
  sociosActivos: number;
  totalPolizas: number;
  polizasVigentes: number;
  totalSiniestros: number;
  siniestrosPendientes: number;
  totalPagos: number;
  montoRecaudado: number;
}

export interface Page<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
}

export interface LoginRequest { username: string; password: string; }
export interface LoginResponse { token: string; username: string; rol: string; socioId?: number; }
