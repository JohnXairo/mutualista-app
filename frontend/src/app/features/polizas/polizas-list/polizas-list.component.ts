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
import { Poliza } from '../../../core/models/models';

@Component({
  selector: 'app-polizas-list',
  standalone: true,
  imports: [CommonModule, RouterLink, MatTableModule, MatPaginatorModule, MatButtonModule, MatIconModule, MatChipsModule, MatCardModule],
  template: `
    <div class="page-container">
      <div class="page-header">
        <h2>P&#243;lizas</h2>
        <button mat-raised-button color="primary" routerLink="/polizas/nueva">
          <mat-icon>add</mat-icon> Nueva P&#243;liza
        </button>
      </div>
      <mat-card>
        <mat-card-content>
          <table mat-table [dataSource]="dataSource" class="full-width">
            <ng-container matColumnDef="numeroPoliza"><th mat-header-cell *matHeaderCellDef>N&#176; P&#243;liza</th><td mat-cell *matCellDef="let p">{{ p.numeroPoliza }}</td></ng-container>
            <ng-container matColumnDef="socio"><th mat-header-cell *matHeaderCellDef>Socio</th><td mat-cell *matCellDef="let p">{{ p.nombreSocio }}</td></ng-container>
            <ng-container matColumnDef="tipo"><th mat-header-cell *matHeaderCellDef>Tipo</th><td mat-cell *matCellDef="let p">{{ p.tipoPoliza }}</td></ng-container>
            <ng-container matColumnDef="suma"><th mat-header-cell *matHeaderCellDef>Suma Asegurada</th><td mat-cell *matCellDef="let p">&#36;{{ p.sumaAsegurada | number:'1.2-2' }}</td></ng-container>
            <ng-container matColumnDef="prima"><th mat-header-cell *matHeaderCellDef>Prima Mensual</th><td mat-cell *matCellDef="let p">&#36;{{ p.primaMensual | number:'1.2-2' }}</td></ng-container>
            <ng-container matColumnDef="estado"><th mat-header-cell *matHeaderCellDef>Estado</th><td mat-cell *matCellDef="let p"><mat-chip [class]="'chip-' + p.estado">{{ p.estado }}</mat-chip></td></ng-container>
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
export class PolizasListComponent implements OnInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  cols = ['numeroPoliza', 'socio', 'tipo', 'suma', 'prima', 'estado'];
  dataSource = new MatTableDataSource<Poliza>();
  constructor(private api: ApiService) {}
  ngOnInit() {
    this.api.getPolizas({ size: 100 }).subscribe(page => {
      this.dataSource.data = page.content;
      this.dataSource.paginator = this.paginator;
    });
  }
}
