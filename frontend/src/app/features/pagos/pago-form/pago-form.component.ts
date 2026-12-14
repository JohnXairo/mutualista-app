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
  selector: 'app-pago-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, MatCardModule, MatFormFieldModule, MatInputModule, MatSelectModule, MatButtonModule],
  template: `
    <div class="page-container">
      <h2>Registrar Pago</h2>
      <mat-card>
        <mat-card-content>
          <form [formGroup]="form" (ngSubmit)="submit()" class="form-grid">
            <mat-form-field appearance="outline">
              <mat-label>ID Póliza</mat-label>
              <input matInput formControlName="polizaId" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Monto ($)</mat-label>
              <input matInput formControlName="monto" type="number">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Fecha de Pago</mat-label>
              <input matInput formControlName="fechaPago" type="date">
            </mat-form-field>
            <mat-form-field appearance="outline">
              <mat-label>Método de Pago</mat-label>
              <mat-select formControlName="metodoPago">
                <mat-option value="EFECTIVO">Efectivo</mat-option>
                <mat-option value="TRANSFERENCIA">Transferencia</mat-option>
                <mat-option value="TARJETA_CREDITO">Tarjeta Crédito</mat-option>
                <mat-option value="TARJETA_DEBITO">Tarjeta Débito</mat-option>
                <mat-option value="DEBITO_AUTOMATICO">Débito Automático</mat-option>
              </mat-select>
            </mat-form-field>
            <mat-form-field appearance="outline" class="full-span">
              <mat-label>Referencia</mat-label>
              <input matInput formControlName="referencia">
            </mat-form-field>
            <div class="actions full-span">
              <button mat-button type="button" (click)="cancel()">Cancelar</button>
              <button mat-raised-button color="primary" type="submit" [disabled]="form.invalid || loading">{{ loading ? 'Procesando...' : 'Registrar Pago' }}</button>
            </div>
          </form>
        </mat-card-content>
      </mat-card>
    </div>
  `,
  styles: [`.form-grid{display:grid;grid-template-columns:1fr 1fr;gap:16px}.full-span{grid-column:1/-1}.actions{display:flex;gap:8px;justify-content:flex-end}`]
})
export class PagoFormComponent {
  form: FormGroup;
  loading = false;
  constructor(private fb: FormBuilder, private api: ApiService, private router: Router) {
    this.form = this.fb.group({
      polizaId: [null, Validators.required],
      monto: [null, [Validators.required, Validators.min(0.01)]],
      fechaPago: ['', Validators.required],
      metodoPago: ['TRANSFERENCIA', Validators.required],
      referencia: ['']
    });
  }
  submit() {
    if (this.form.invalid) return;
    this.loading = true;
    this.api.createPago(this.form.value).subscribe({
      next: () => this.router.navigate(['/pagos']),
      error: () => this.loading = false
    });
  }
  cancel() { this.router.navigate(['/pagos']); }
}
