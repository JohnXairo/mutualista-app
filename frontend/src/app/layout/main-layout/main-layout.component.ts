import { Component, OnInit } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatListModule } from '@angular/material/list';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { CommonModule } from '@angular/common';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-main-layout',
  standalone: true,
  imports: [RouterOutlet, RouterLink, RouterLinkActive, CommonModule,
    MatSidenavModule, MatToolbarModule, MatListModule, MatIconModule, MatButtonModule],
  template: `
    <mat-sidenav-container class="sidenav-container">
      <mat-sidenav #sidenav mode="side" opened class="sidenav">
        <div class="sidenav-header">
          <mat-icon class="logo-icon">shield</mat-icon>
          <span class="logo-text">Mutualista</span>
        </div>
        <mat-nav-list>
          <a mat-list-item routerLink="/dashboard" routerLinkActive="active-link">
            <mat-icon matListItemIcon>dashboard</mat-icon>
            <span matListItemTitle>Dashboard</span>
          </a>
          <a mat-list-item routerLink="/socios" routerLinkActive="active-link">
            <mat-icon matListItemIcon>people</mat-icon>
            <span matListItemTitle>Socios</span>
          </a>
          <a mat-list-item routerLink="/polizas" routerLinkActive="active-link">
            <mat-icon matListItemIcon>description</mat-icon>
            <span matListItemTitle>Pólizas</span>
          </a>
          <a mat-list-item routerLink="/siniestros" routerLinkActive="active-link">
            <mat-icon matListItemIcon>report_problem</mat-icon>
            <span matListItemTitle>Siniestros</span>
          </a>
          <a mat-list-item routerLink="/pagos" routerLinkActive="active-link">
            <mat-icon matListItemIcon>payments</mat-icon>
            <span matListItemTitle>Pagos</span>
          </a>
        </mat-nav-list>
      </mat-sidenav>
      <mat-sidenav-content>
        <mat-toolbar color="primary">
          <span>Sistema de Gestión Mutualista</span>
          <span class="spacer"></span>
          <span class="user-info">{{ user?.username }} ({{ user?.rol }})</span>
          <button mat-icon-button (click)="logout()" title="Cerrar sesión">
            <mat-icon>logout</mat-icon>
          </button>
        </mat-toolbar>
        <div class="content">
          <router-outlet />
        </div>
      </mat-sidenav-content>
    </mat-sidenav-container>
  `,
  styles: [`
    .sidenav-container { height: 100vh; }
    .sidenav { width: 240px; background: #3f51b5; color: white; }
    .sidenav-header { display: flex; align-items: center; gap: 12px; padding: 20px 16px; border-bottom: 1px solid rgba(255,255,255,0.2); }
    .logo-icon { font-size: 2rem; width: 2rem; height: 2rem; }
    .logo-text { font-size: 1.3rem; font-weight: 500; }
    .sidenav mat-nav-list a { color: rgba(255,255,255,0.85); }
    .active-link { background: rgba(255,255,255,0.15) !important; color: white !important; }
    .spacer { flex: 1; }
    .user-info { font-size: 0.85rem; margin-right: 8px; }
    .content { padding: 24px; }
  `]
})
export class MainLayoutComponent implements OnInit {
  user = this.auth.getUser();
  constructor(private auth: AuthService) {}
  ngOnInit() { this.user = this.auth.getUser(); }
  logout() { this.auth.logout(); }
}
