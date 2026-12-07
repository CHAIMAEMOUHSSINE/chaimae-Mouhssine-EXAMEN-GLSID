import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import {BeneficiaryComponent} from './ui/beneficiary/beneficiary.component';
import {TransfersComponent} from './ui/transfers/transfers.component';
import {AuthGuard} from '../guards/auth-guards';


const routes: Routes = [
  { path: '', redirectTo: 'products', pathMatch: 'full' },
  { path: 'Beneficiary', component: BeneficiaryComponent, canActivate: [AuthGuard], data: { roles: ['ADMIN', 'USER'] } },
  { path: 'Transfer', component: TransfersComponent, canActivate: [AuthGuard], data: { roles: ['USER'] } }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule],
})
export class AppRoutingModule {}
