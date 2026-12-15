import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { ApiService } from '../../core/services/api.service';
import { Dashboard } from '../../core/models/models';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink, MatCardModule, MatIconModule, MatButtonModule],
  template: `
    <div class="page-container">
      <h2>Dashboard</h2>
      <div class="stats-grid" *ngIf="data">
        <mat-card class="stat-card">
          <mat-icon color="primary">people</mat-icon>
          <div class="stat-number">{{ data.totalSocios }}</div>
          <div class="stat-label">Total Socios</div>
          <div class="stat-sub">{{ data.sociosActivos }} activos</div>
        </mat-card>
        <mat-card class="stat-card">
          <mat-icon color="primary">description</mat-icon>
          <div class="stat-number">{{ data.totalPolizas }}</div>
          <div class="stat-label">Total P&#243;lizas</div>
          <div class="stat-sub">{{ data.polizasVigentes }} vigentes</div>
        </mat-card>
        <mat-card class="stat-card">
          <mat-icon color="warn">report_problem</mat-icon>
          <div class="stat-number">{{ data.totalSiniestros }}</div>
          <div class="stat-label">Siniestros</div>
          <div class="stat-sub">{{ data.siniestrosPendientes }} pendientes</div>
        </mat-card>
        <mat-card class="stat-card">
          <mat-icon style="color:#4caf50">payments</mat-icon>
          <div class="stat-number">&#36;{{ data.montoRecaudado | number:'1.2-2' }}</div>
          <div class="stat-label">Recaudado</div>
          <div class="stat-sub">{{ data.totalPagos }} pagos</div>
        </mat-card>
      </div>
      <div class="quick-actions">
        <h3>Acciones R&#225;pidas</h3>
        <button mat-raised-button color="primary" routerLink="/socios/nuevo"><mat-icon>person_add</mat-icon> Nuevo Socio</button>
        <button mat-raised-button color="accent" routerLink="/polizas/nueva"><mat-icon>add</mat-icon> Nueva P&#243;liza</button>
        <button mat-raised-button routerLink="/siniestros/nuevo"><mat-icon>report</mat-icon> Registrar Siniestro</button>
        <button mat-raised-button routerLink="/pagos/nuevo"><mat-icon>payment</mat-icon> Registrar Pago</button>
      </div>
    </div>
  `,
  styles: [`
    .stats-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px; margin-bottom: 24px; }
    .stat-card { text-align: center; padding: 20px; }
    .stat-card mat-icon { font-size: 2.5rem; width: 2.5rem; height: 2.5rem; }
    .stat-number { font-size: 2rem; font-weight: 500; color: #3f51b5; margin: 8px 0 4px; }
    .stat-label { color: rgba(0,0,0,.54); }
    .stat-sub { font-size: 0.8rem; color: rgba(0,0,0,.38); margin-top: 4px; }
    .quick-actions { display: flex; gap: 12px; flex-wrap: wrap; align-items: center; }
    .quick-actions h3 { width: 100%; margin-bottom: 0; }
    button mat-icon { margin-right: 6px; }
  `]
})
export class DashboardComponent implements OnInit {
  data?: Dashboard;
  constructor(private api: ApiService) {}
  ngOnInit() { this.api.getDashboard().subscribe(d => this.data = d); }
}
