import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatPaginatorModule, MatPaginator } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatChipsModule } from '@angular/material/chips';
import { MatCardModule } from '@angular/material/card';
import { ApiService } from '../../../core/services/api.service';
import { Siniestro } from '../../../core/models/models';

@Component({
  selector: 'app-siniestros-list',
  standalone: true,
  imports: [CommonModule, RouterLink, MatTableModule, MatPaginatorModule, MatButtonModule, MatIconModule, MatChipsModule, MatCardModule],
  template: `
    <div class="page-container">
      <div class="page-header">
        <h2>Siniestros</h2>
        <button mat-raised-button color="primary" routerLink="/siniestros/nuevo">
          <mat-icon>report</mat-icon> Registrar Siniestro
        </button>
      </div>
      <mat-card>
        <mat-card-content>
          <table mat-table [dataSource]="dataSource" class="full-width">
            <ng-container matColumnDef="numeroSiniestro"><th mat-header-cell *matHeaderCellDef>N&#176; Siniestro</th><td mat-cell *matCellDef="let s">{{ s.numeroSiniestro }}</td></ng-container>
            <ng-container matColumnDef="socio"><th mat-header-cell *matHeaderCellDef>Socio</th><td mat-cell *matCellDef="let s">{{ s.nombreSocio }}</td></ng-container>
            <ng-container matColumnDef="tipo"><th mat-header-cell *matHeaderCellDef>Tipo</th><td mat-cell *matCellDef="let s">{{ s.tipoSiniestro }}</td></ng-container>
            <ng-container matColumnDef="fecha"><th mat-header-cell *matHeaderCellDef>Fecha</th><td mat-cell *matCellDef="let s">{{ s.fechaOcurrencia }}</td></ng-container>
            <ng-container matColumnDef="monto"><th mat-header-cell *matHeaderCellDef>Monto Reclamado</th><td mat-cell *matCellDef="let s">&#36;{{ s.montoReclamado | number:'1.2-2' }}</td></ng-container>
            <ng-container matColumnDef="estado"><th mat-header-cell *matHeaderCellDef>Estado</th><td mat-cell *matCellDef="let s"><mat-chip [class]="'chip-' + s.estado">{{ s.estado }}</mat-chip></td></ng-container>
            <tr mat-header-row *matHeaderRowDef="cols"></tr>
            <tr mat-row *matRowDef="let row; columns: cols;"></tr>
          </table>
          <mat-paginator [pageSizeOptions]="[10, 25, 50]" showFirstLastButtons></mat-paginator>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`.page-header{display:flex;justify-content:space-between;align-items:center;margin-bottom:16px}.full-width{width:100%}`]
})
export class SiniestrosListComponent implements OnInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  cols = ['numeroSiniestro', 'socio', 'tipo', 'fecha', 'monto', 'estado'];
  dataSource = new MatTableDataSource<Siniestro>();
  constructor(private api: ApiService) {}
  ngOnInit() {
    this.api.getSiniestros({ size: 100 }).subscribe(page => {
      this.dataSource.data = page.content;
      this.dataSource.paginator = this.paginator;
    });
  }
}
