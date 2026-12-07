import { TestBed } from '@angular/core/testing';
import { ActivatedRouteSnapshot, Router, RouterStateSnapshot } from '@angular/router';
import { KeycloakService } from 'keycloak-angular';
import {AuthGuard} from './auth-guards';


describe('AuthGuard', () => {
  const keycloakService = {
    isLoggedIn: () => Promise.resolve(true),
    getUserRoles: () => Promise.resolve(['USER']),
    login: () => Promise.resolve()
  };

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        AuthGuard,
        { provide: Router, useValue: { navigate: () => Promise.resolve(true) } },
        { provide: KeycloakService, useValue: keycloakService }
      ]
    });
  });

  it('should be created', () => {
    expect(TestBed.inject(AuthGuard)).toBeTruthy();
  });

  it('should allow a USER through a route available to ADMIN or USER', async () => {
    const guard = TestBed.inject(AuthGuard);
    const route = new ActivatedRouteSnapshot();
    route.data = { roles: ['ADMIN', 'USER'] };
    const state = { url: '/products' } as RouterStateSnapshot;

    await expect(guard.canActivate(route, state)).resolves.toBe(true);
  });
});
