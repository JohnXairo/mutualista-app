import { Routes } from '@angular/router';
import { authGuard } from './core/guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: 'login', loadComponent: () => import('./features/auth/login/login.component').then(m => m.LoginComponent) },
  {
    path: '',
    loadComponent: () => import('./layout/main-layout/main-layout.component').then(m => m.MainLayoutComponent),
    canActivate: [authGuard],
    children: [
      { path: 'dashboard', loadComponent: () => import('./features/dashboard/dashboard.component').then(m => m.DashboardComponent) },
      { path: 'socios', loadComponent: () => import('./features/socios/socios-list/socios-list.component').then(m => m.SociosListComponent) },
      { path: 'socios/nuevo', loadComponent: () => import('./features/socios/socio-form/socio-form.component').then(m => m.SocioFormComponent) },
      { path: 'socios/:id', loadComponent: () => import('./features/socios/socio-detail/socio-detail.component').then(m => m.SocioDetailComponent) },
      { path: 'polizas', loadComponent: () => import('./features/polizas/polizas-list/polizas-list.component').then(m => m.PolizasListComponent) },
      { path: 'polizas/nueva', loadComponent: () => import('./features/polizas/poliza-form/poliza-form.component').then(m => m.PolizaFormComponent) },
      { path: 'siniestros', loadComponent: () => import('./features/siniestros/siniestros-list/siniestros-list.component').then(m => m.SiniestrosListComponent) },
      { path: 'siniestros/nuevo', loadComponent: () => import('./features/siniestros/siniestro-form/siniestro-form.component').then(m => m.SiniestroFormComponent) },
      { path: 'pagos', loadComponent: () => import('./features/pagos/pagos-list/pagos-list.component').then(m => m.PagosListComponent) },
      { path: 'pagos/nuevo', loadComponent: () => import('./features/pagos/pago-form/pago-form.component').then(m => m.PagoFormComponent) }
    ]
  },
  { path: '**', redirectTo: '/dashboard' }
];
