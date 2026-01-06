import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';

export interface Notification {
  type: 'success' | 'error' | 'info' | 'warning';
  message: string;
  duration?: number;
}

@Injectable({
  providedIn: 'root'
})
export class NotificationService {

  private notificationSubject = new BehaviorSubject<Notification | null>(null);
  public notification$ = this.notificationSubject.asObservable();

  constructor() { }

  /**
   * Mostrar notificação de sucesso
   */
  success(message: string, duration: number = 3000): void {
    this.show({ type: 'success', message, duration });
  }

  /**
   * Mostrar notificação de erro
   */
  error(message: string, duration: number = 5000): void {
    this.show({ type: 'error', message, duration });
  }

  /**
   * Mostrar notificação de informação
   */
  info(message: string, duration: number = 3000): void {
    this.show({ type: 'info', message, duration });
  }

  /**
   * Mostrar notificação de aviso
   */
  warning(message: string, duration: number = 4000): void {
    this.show({ type: 'warning', message, duration });
  }

  /**
   * Mostrar notificação
   */
  private show(notification: Notification): void {
    this.notificationSubject.next(notification);

    if (notification.duration) {
      setTimeout(() => {
        this.notificationSubject.next(null);
      }, notification.duration);
    }
  }
}

