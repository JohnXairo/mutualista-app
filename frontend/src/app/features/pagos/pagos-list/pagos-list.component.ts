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
import { Pago } from '../../../core/models/models';

@Component({
  selector: 'app-pagos-list',
  standalone: true,
  imports: [CommonModule, RouterLink, MatTableModule, MatPaginatorModule, MatButtonModule, MatIconModule, MatChipsModule, MatCardModule],
  template: `
    <div class="page-container">
      <div class="page-header">
        <h2>Pagos</h2>
        <button mat-raised-button color="primary" routerLink="/pagos/nuevo">
          <mat-icon>payment</mat-icon> Registrar Pago
        </button>
      </div>
      <mat-card>
        <mat-card-content>
          <table mat-table [dataSource]="dataSource" class="full-width">
            <ng-container matColumnDef="recibo"><th mat-header-cell *matHeaderCellDef>N&#176; Recibo</th><td mat-cell *matCellDef="let p">{{ p.numeroRecibo }}</td></ng-container>
            <ng-container matColumnDef="socio"><th mat-header-cell *matHeaderCellDef>Socio</th><td mat-cell *matCellDef="let p">{{ p.nombreSocio }}</td></ng-container>
            <ng-container matColumnDef="poliza"><th mat-header-cell *matHeaderCellDef>P&#243;liza</th><td mat-cell *matCellDef="let p">{{ p.numeroPoliza }}</td></ng-container>
            <ng-container matColumnDef="monto"><th mat-header-cell *matHeaderCellDef>Monto</th><td mat-cell *matCellDef="let p">&#36;{{ p.monto | number:'1.2-2' }}</td></ng-container>
            <ng-container matColumnDef="fecha"><th mat-header-cell *matHeaderCellDef>Fecha Pago</th><td mat-cell *matCellDef="let p">{{ p.fechaPago }}</td></ng-container>
            <ng-container matColumnDef="metodo"><th mat-header-cell *matHeaderCellDef>M&#233;todo</th><td mat-cell *matCellDef="let p">{{ p.metodoPago }}</td></ng-container>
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
export class PagosListComponent implements OnInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  cols = ['recibo', 'socio', 'poliza', 'monto', 'fecha', 'metodo', 'estado'];
  dataSource = new MatTableDataSource<Pago>();
  constructor(private api: ApiService) {}
  ngOnInit() {
    this.api.getPagos({ size: 100 }).subscribe(page => {
      this.dataSource.data = page.content;
      this.dataSource.paginator = this.paginator;
    });
  }
}
