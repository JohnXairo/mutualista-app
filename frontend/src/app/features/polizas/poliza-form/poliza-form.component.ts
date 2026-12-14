import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { ApiService } from '../../../core/services/api.service';

@Component({
  selector: 'app-poliza-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, MatCardModule, MatFormFieldModule, MatInputModule, MatSelectModule, MatButtonModule],
  template: `
    <div class="page-container">
      <h2>Nueva Póliza</h2>
      <mat-card>
        <mat-card-content>
          <form [formGroup]="form" (ngSubmit)="submit()" class="form-grid">
            <mat-form-field appearance="outline">
              <mat-label>ID Socio</mat-label>
              <input matInput formControlName="socioId" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Tipo de Póliza</mat-label>
              <mat-select formControlName="tipoPoliza">
                <mat-option value="VIDA">Vida</mat-option>
                <mat-option value="SALUD">Salud</mat-option>
                <mat-option value="ACCIDENTES">Accidentes</mat-option>
                <mat-option value="GASTOS_MEDICOS">Gastos Médicos</mat-option>
                <mat-option value="FUNERARIA">Funeraria</mat-option>
              </mat-select>
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Suma Asegurada ($)</mat-label>
              <input matInput formControlName="sumaAsegurada" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Prima Mensual ($)</mat-label>
              <input matInput formControlName="primaMensual" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Fecha Inicio</mat-label>
              <input matInput formControlName="fechaInicio" type="date">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Fecha Fin</mat-label>
              <input matInput formControlName="fechaFin" type="date">
            </mat-form-field>
            <mat-form-field appearance="outline" class="full-span">
              <mat-label>Descripción</mat-label>
              <textarea matInput formControlName="descripcion" rows="3"></textarea>
            </mat-form-field>
            <div class="actions full-span">
              <button mat-button type="button" (click)="cancel()">Cancelar</button>
              <button mat-raised-button color="primary" type="submit" [disabled]="form.invalid || loading">{{ loading ? 'Guardando...' : 'Guardar' }}</button>
            </div>
          </form>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`.form-grid{display:grid;grid-template-columns:1fr 1fr;gap:16px}.full-span{grid-column:1/-1}.actions{display:flex;gap:8px;justify-content:flex-end}`]
})
export class PolizaFormComponent {
  form: FormGroup;
  loading = false;
  constructor(private fb: FormBuilder, private api: ApiService, private router: Router) {
    this.form = this.fb.group({
      socioId: [null, Validators.required],
      tipoPoliza: ['VIDA', Validators.required],
      sumaAsegurada: [null, [Validators.required, Validators.min(0.01)]],
      primaMensual: [null, [Validators.required, Validators.min(0.01)]],
      fechaInicio: ['', Validators.required],
      fechaFin: [''],
      descripcion: ['']
    });
  }
  submit() {
    if (this.form.invalid) return;
    this.loading = true;
    this.api.createPoliza(this.form.value).subscribe({
      next: () => this.router.navigate(['/polizas']),
      error: () => this.loading = false
    });
  }
  cancel() { this.router.navigate(['/polizas']); }
}
