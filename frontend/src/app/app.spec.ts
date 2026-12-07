import { TestBed } from '@angular/core/testing';
import { Router } from '@angular/router';
import { AppRoutingModule } from './app-routing-module';

describe('AppRoutingModule', () => {
  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [AppRoutingModule],
    });
  });

  it('should route the home page to products for ADMIN and USER roles', () => {
    const routes = TestBed.inject(Router).config;
    const productsRoute = routes.find(route => route.path === 'products');

    expect(routes.find(route => route.path === '')?.redirectTo).toBe('products');
    expect(productsRoute?.data?.['roles']).toEqual(['ADMIN', 'USER']);
  });
});
