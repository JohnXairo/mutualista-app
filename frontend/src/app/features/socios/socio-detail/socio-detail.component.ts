import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatChipsModule } from '@angular/material/chips';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatDividerModule } from '@angular/material/divider';
import { MatTableModule } from '@angular/material/table';
import { ApiService } from '../../../core/services/api.service';
import { Socio, Poliza } from '../../../core/models/models';

@Component({
  selector: 'app-socio-detail',
  standalone: true,
  imports: [CommonModule, RouterLink, MatCardModule, MatChipsModule, MatButtonModule, MatIconModule, MatDividerModule, MatTableModule],
  template: `
    <div class="page-container" *ngIf="socio">
      <div class="page-header">
        <h2>{{ socio.nombres }} {{ socio.apellidos }}</h2>
        <button mat-stroked-button routerLink="/socios"><mat-icon>arrow_back</mat-icon> Volver</button>
      </div>
      <div class="detail-grid">
        <mat-card>
          <mat-card-header><mat-card-title>Datos Personales</mat-card-title></mat-card-header>
          <mat-card-content>
            <div class="field"><span>N&#176; Socio:</span> <strong>{{ socio.numeroSocio }}</strong></div>
            <div class="field"><span>Documento:</span> {{ socio.tipoDocumento }}: {{ socio.numeroDocumento }}</div>
            <div class="field"><span>Email:</span> {{ socio.email }}</div>
            <div class="field"><span>Tel&#233;fono:</span> {{ socio.telefono }}</div>
            <div class="field"><span>Ciudad:</span> {{ socio.ciudad }}</div>
            <div class="field"><span>Estado:</span>
              <mat-chip [class]="'chip-' + socio.estado">{{ socio.estado }}</mat-chip>
            </div>
          </mat-card-content>
        </mat-card>
        <mat-card>
          <mat-card-header>
            <mat-card-title>P&#243;lizas</mat-card-title>
            <span class="spacer"></span>
            <button mat-mini-fab color="primary" routerLink="/polizas/nueva" title="Nueva p&#243;liza">
              <mat-icon>add</mat-icon>
            </button>
          </mat-card-header>
          <mat-card-content>
            <table mat-table [dataSource]="polizas" class="full-width" *ngIf="polizas.length">
              <ng-container matColumnDef="numeroPoliza">
                <th mat-header-cell *matHeaderCellDef>N&#176; P&#243;liza</th>
                <td mat-cell *matCellDef="let p">{{ p.numeroPoliza }}</td>
              </ng-container>
              <ng-container matColumnDef="tipo">
                <th mat-header-cell *matHeaderCellDef>Tipo</th>
                <td mat-cell *matCellDef="let p">{{ p.tipoPoliza }}</td>
              </ng-container>
              <ng-container matColumnDef="prima">
                <th mat-header-cell *matHeaderCellDef>Prima</th>
                <td mat-cell *matCellDef="let p">&#36;{{ p.primaMensual | number:'1.2-2' }}</td>
              </ng-container>
              <ng-container matColumnDef="estado">
                <th mat-header-cell *matHeaderCellDef>Estado</th>
                <td mat-cell *matCellDef="let p">
                  <mat-chip [class]="'chip-' + p.estado">{{ p.estado }}</mat-chip>
                </td>
              </ng-container>
              <tr mat-header-row *matHeaderRowDef="polizaCols"></tr>
              <tr mat-row *matRowDef="let row; columns: polizaCols;"></tr>
            </table>
            <p *ngIf="!polizas.length" class="empty">Sin p&#243;lizas registradas</p>
          </mat-card-content>
        </mat-card>
      </div>
    </div>
  `,
  styles: [`
    .page-header{display:flex;justify-content:space-between;align-items:center;margin-bottom:16px}
    .detail-grid{display:grid;grid-template-columns:1fr 2fr;gap:16px}
    .field{margin-bottom:8px;display:flex;gap:8px;align-items:center}
    .field span{color:rgba(0,0,0,.54);min-width:100px}
    .spacer{flex:1}
    .full-width{width:100%}
    .empty{color:rgba(0,0,0,.38);text-align:center;padding:16px}
  `]
})
export class SocioDetailComponent implements OnInit {
  socio?: Socio;
  polizas: Poliza[] = [];
  polizaCols = ['numeroPoliza', 'tipo', 'prima', 'estado'];

  constructor(private route: ActivatedRoute, private api: ApiService) {}

  ngOnInit() {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    this.api.getSocio(id).subscribe(s => this.socio = s);
    this.api.getPolizas({ socioId: id, size: 50 }).subscribe(p => this.polizas = p.content);
  }
}
