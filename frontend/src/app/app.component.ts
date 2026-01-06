import { Component, OnInit } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { NotificationService, Notification } from './services/notification.service';
import { filter } from 'rxjs/operators';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent implements OnInit {

  title = 'Gerenciador de Beneficiários';
  currentRoute = '';
  notification: Notification | null = null;

  constructor(
    private notificationService: NotificationService,
    private router: Router
  ) { }

  ngOnInit(): void {
    // Monitorar notificações
    this.notificationService.notification$.subscribe(
      (notif) => {
        this.notification = notif;
      }
    );

    // Atualizar rota atual
    this.router.events.pipe(
      filter(event => event instanceof NavigationEnd)
    ).subscribe((event: any) => {
      this.currentRoute = event.urlAfterRedirects;
    });
  }

  /**
   * Fechar notificação
   */
  closeNotification(): void {
    this.notification = null;
  }

  /**
   * Obter classe CSS para notificação
   */
  getNotificationClass(): string {
    if (!this.notification) return '';

    const classMap: { [key: string]: string } = {
      'success': 'alert-success',
      'error': 'alert-danger',
      'info': 'alert-info',
      'warning': 'alert-warning'
    };

    return classMap[this.notification.type] || 'alert-info';
  }

  /**
   * Obter ícone para notificação
   */
  getNotificationIcon(): string {
    if (!this.notification) return '';

    const iconMap: { [key: string]: string } = {
      'success': 'fas fa-check-circle',
      'error': 'fas fa-exclamation-circle',
      'info': 'fas fa-info-circle',
      'warning': 'fas fa-exclamation-triangle'
    };

    return iconMap[this.notification.type] || 'fas fa-info-circle';
  }

  /**
   * Verificar se está na página home
   */
  isHome(): boolean {
    return this.currentRoute === '/' || this.currentRoute === '/beneficios';
  }
}

