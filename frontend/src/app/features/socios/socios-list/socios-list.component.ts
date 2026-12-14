import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatTableModule, MatTableDataSource } from '@angular/material/table';
import { MatPaginatorModule, MatPaginator } from '@angular/material/paginator';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatChipsModule } from '@angular/material/chips';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatCardModule } from '@angular/material/card';
import { ApiService } from '../../../core/services/api.service';
import { Socio } from '../../../core/models/models';

@Component({
  selector: 'app-socios-list',
  standalone: true,
  imports: [CommonModule, RouterLink, MatTableModule, MatPaginatorModule, MatButtonModule,
    MatIconModule, MatChipsModule, MatFormFieldModule, MatInputModule, MatCardModule],
  template: `
    <div class="page-container">
      <div class="page-header">
        <h2>Socios</h2>
        <button mat-raised-button color="primary" routerLink="/socios/nuevo">
          <mat-icon>person_add</mat-icon> Nuevo Socio
        </button>
      </div>
      <mat-card>
        <mat-card-content>
          <mat-form-field appearance="outline">
            <mat-label>Buscar</mat-label>
            <input matInput (keyup)="applyFilter($event)" placeholder="Nombre, apellido...">
            <mat-icon matSuffix>search</mat-icon>
          </mat-form-field>
          <table mat-table [dataSource]="dataSource" class="full-width">
            <ng-container matColumnDef="numeroSocio">
              <th mat-header-cell *matHeaderCellDef>N° Socio</th>
              <td mat-cell *matCellDef="let s">{{ s.numeroSocio }}</td>
            </ng-container>
            <ng-container matColumnDef="nombre">
              <th mat-header-cell *matHeaderCellDef>Nombre</th>
              <td mat-cell *matCellDef="let s">{{ s.nombres }} {{ s.apellidos }}</td>
            </ng-container>
            <ng-container matColumnDef="documento">
              <th mat-header-cell *matHeaderCellDef>Documento</th>
              <td mat-cell *matCellDef="let s">{{ s.tipoDocumento }}: {{ s.numeroDocumento }}</td>
            </ng-container>
            <ng-container matColumnDef="email">
              <th mat-header-cell *matHeaderCellDef>Email</th>
              <td mat-cell *matCellDef="let s">{{ s.email }}</td>
            </ng-container>
            <ng-container matColumnDef="estado">
              <th mat-header-cell *matHeaderCellDef>Estado</th>
              <td mat-cell *matCellDef="let s">
                <mat-chip [class]="'chip-' + s.estado">{{ s.estado }}</mat-chip>
              </td>
            </ng-container>
            <ng-container matColumnDef="acciones">
              <th mat-header-cell *matHeaderCellDef>Acciones</th>
              <td mat-cell *matCellDef="let s">
                <button mat-icon-button [routerLink]="['/socios', s.id]" title="Ver detalle">
                  <mat-icon>visibility</mat-icon>
                </button>
              </td>
            </ng-container>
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
export class SociosListComponent implements OnInit {
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  cols = ['numeroSocio', 'nombre', 'documento', 'email', 'estado', 'acciones'];
  dataSource = new MatTableDataSource<Socio>();

  constructor(private api: ApiService) {}

  ngOnInit() {
    this.api.getSocios({ size: 100 }).subscribe(page => {
      this.dataSource.data = page.content;
      this.dataSource.paginator = this.paginator;
    });
  }

  applyFilter(event: Event) {
    this.dataSource.filter = (event.target as HTMLInputElement).value.trim().toLowerCase();
  }
}
