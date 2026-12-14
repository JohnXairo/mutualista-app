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
  selector: 'app-siniestro-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, MatCardModule, MatFormFieldModule, MatInputModule, MatSelectModule, MatButtonModule],
  template: `
    <div class="page-container">
      <h2>Registrar Siniestro</h2>
      <mat-card>
        <mat-card-content>
          <form [formGroup]="form" (ngSubmit)="submit()" class="form-grid">
            <mat-form-field appearance="outline">
              <mat-label>ID Póliza</mat-label>
              <input matInput formControlName="polizaId" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Tipo de Siniestro</mat-label>
              <mat-select formControlName="tipoSiniestro">
                <mat-option value="MUERTE">Muerte</mat-option>
                <mat-option value="ENFERMEDAD">Enfermedad</mat-option>
                <mat-option value="ACCIDENTE">Accidente</mat-option>
                <mat-option value="INVALIDEZ">Invalidez</mat-option>
                <mat-option value="HOSPITALIZACION">Hospitalización</mat-option>
              </mat-select>
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Fecha de Ocurrencia</mat-label>
              <input matInput formControlName="fechaOcurrencia" type="date">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Monto Reclamado ($)</mat-label>
              <input matInput formControlName="montoReclamado" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline" class="full-span">
              <mat-label>Descripción del Siniestro</mat-label>
              <textarea matInput formControlName="descripcion" rows="4"></textarea>
            </mat-form-field>
            <div class="actions full-span">
              <button mat-button type="button" (click)="cancel()">Cancelar</button>
              <button mat-raised-button color="primary" type="submit" [disabled]="form.invalid || loading">{{ loading ? 'Guardando...' : 'Registrar' }}</button>
            </div>
          </form>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`.form-grid{display:grid;grid-template-columns:1fr 1fr;gap:16px}.full-span{grid-column:1/-1}.actions{display:flex;gap:8px;justify-content:flex-end}`]
})
export class SiniestroFormComponent {
  form: FormGroup;
  loading = false;
  constructor(private fb: FormBuilder, private api: ApiService, private router: Router) {
    this.form = this.fb.group({
      polizaId: [null, Validators.required],
      tipoSiniestro: ['ACCIDENTE', Validators.required],
      fechaOcurrencia: ['', Validators.required],
      montoReclamado: [null],
      descripcion: ['', Validators.required]
    });
  }
  submit() {
    if (this.form.invalid) return;
    this.loading = true;
    this.api.createSiniestro(this.form.value).subscribe({
      next: () => this.router.navigate(['/siniestros']),
      error: () => this.loading = false
    });
  }
  cancel() { this.router.navigate(['/siniestros']); }
}
