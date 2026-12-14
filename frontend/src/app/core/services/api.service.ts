import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Dashboard, Page, Pago, Poliza, Siniestro, Socio } from '../models/models';

@Injectable({ providedIn: 'root' })
export class ApiService {
  private base = '/api';
  constructor(private http: HttpClient) {}

  getDashboard(): Observable<Dashboard> {
    return this.http.get<Dashboard>(`${this.base}/auth/dashboard`);
  }

  // Socios
  getSocios(params?: any): Observable<Page<Socio>> {
    return this.http.get<Page<Socio>>(`${this.base}/socios`, { params: new HttpParams({ fromObject: params || {} }) });
  }
  getSocio(id: number): Observable<Socio> {
    return this.http.get<Socio>(`${this.base}/socios/${id}`);
  }
  createSocio(data: any): Observable<Socio> {
    return this.http.post<Socio>(`${this.base}/socios`, data);
  }
  updateSocio(id: number, data: any): Observable<Socio> {
    return this.http.put<Socio>(`${this.base}/socios/${id}`, data);
  }
  cambiarEstadoSocio(id: number, estado: string): Observable<Socio> {
    return this.http.patch<Socio>(`${this.base}/socios/${id}/estado?estado=${estado}`, {});
  }

  // Polizas
  getPolizas(params?: any): Observable<Page<Poliza>> {
    return this.http.get<Page<Poliza>>(`${this.base}/polizas`, { params: new HttpParams({ fromObject: params || {} }) });
  }
  getPoliza(id: number): Observable<Poliza> {
    return this.http.get<Poliza>(`${this.base}/polizas/${id}`);
  }
  createPoliza(data: any): Observable<Poliza> {
    return this.http.post<Poliza>(`${this.base}/polizas`, data);
  }
  cambiarEstadoPoliza(id: number, estado: string): Observable<Poliza> {
    return this.http.patch<Poliza>(`${this.base}/polizas/${id}/estado?estado=${estado}`, {});
  }

  // Siniestros
  getSiniestros(params?: any): Observable<Page<Siniestro>> {
    return this.http.get<Page<Siniestro>>(`${this.base}/siniestros`, { params: new HttpParams({ fromObject: params || {} }) });
  }
  createSiniestro(data: any): Observable<Siniestro> {
    return this.http.post<Siniestro>(`${this.base}/siniestros`, data);
  }
  resolverSiniestro(id: number, data: any): Observable<Siniestro> {
    return this.http.patch<Siniestro>(`${this.base}/siniestros/${id}/resolver`, data);
  }

  // Pagos
  getPagos(params?: any): Observable<Page<Pago>> {
    return this.http.get<Page<Pago>>(`${this.base}/pagos`, { params: new HttpParams({ fromObject: params || {} }) });
  }
  createPago(data: any): Observable<Pago> {
    return this.http.post<Pago>(`${this.base}/pagos`, data);
  }
}
