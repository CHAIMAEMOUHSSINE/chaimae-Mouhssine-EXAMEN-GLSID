import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth-guard';
import { Customers } from  './ui/customers/customers';
import { Products } from './ui/products/products';

const routes: Routes = [
  { path: '', redirectTo: 'products', pathMatch: 'full' },
  { path: 'products', component: Products, canActivate: [AuthGuard], data: { roles: ['ADMIN', 'USER'] } },
  { path: 'customers', component: Customers, canActivate: [AuthGuard], data: { roles: ['USER'] } }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
