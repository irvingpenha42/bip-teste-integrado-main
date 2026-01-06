import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { BeneficioService } from '../../services/beneficio.service';
import { NotificationService } from '../../services/notification.service';
import { Beneficio } from '../../models/beneficio';

@Component({
  selector: 'app-beneficio-detail',
  templateUrl: './beneficio-detail.component.html',
  styleUrls: ['./beneficio-detail.component.css']
})
export class BeneficioDetailComponent implements OnInit {

  beneficio: Beneficio | null = null;
  loading = false;
  error: string | null = null;
  beneficioId: number | null = null;

  constructor(
    private beneficioService: BeneficioService,
    private notificationService: NotificationService,
    private route: ActivatedRoute,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.beneficioId = params['id'];
        this.carregarBeneficiario();
      }
    });
  }

  /**
   * Carregar dados do beneficiário
   */
  private carregarBeneficiario(): void {
    if (!this.beneficioId) return;

    this.loading = true;
    this.error = null;

    this.beneficioService.buscarPorId(this.beneficioId).subscribe({
      next: (beneficio) => {
        this.beneficio = beneficio;
        this.loading = false;
      },
      error: (erro) => {
        this.error = 'Erro ao carregar beneficiário: ' + erro.message;
        this.notificationService.error(this.error);
        this.loading = false;
      }
    });
  }

  /**
   * Editar beneficiário
   */
  editar(): void {
    if (this.beneficioId) {
      this.router.navigate(['/beneficios', this.beneficioId, 'editar']);
    }
  }

  /**
   * Deletar beneficiário
   */
  deletar(): void {
    if (!this.beneficioId) return;

    if (confirm('Tem certeza que deseja deletar este beneficiário?')) {
      this.beneficioService.deletar(this.beneficioId).subscribe({
        next: () => {
          this.notificationService.success('Beneficiário deletado com sucesso');
          this.router.navigate(['/beneficios']);
        },
        error: (erro) => {
          this.notificationService.error('Erro ao deletar: ' + erro.message);
        }
      });
    }
  }

  /**
   * Voltar para lista
   */
  voltar(): void {
    this.router.navigate(['/beneficios']);
  }

  /**
   * Formatar valor para moeda
   */
  formatarValor(valor: number): string {
    return new Intl.NumberFormat('pt-BR', {
      style: 'currency',
      currency: 'BRL'
    }).format(valor);
  }

  /**
   * Obter classe CSS para status
   */
  getStatusClass(): string {
    return this.beneficio?.ativo ? 'badge-success' : 'badge-danger';
  }

  /**
   * Obter texto do status
   */
  getStatusText(): string {
    return this.beneficio?.ativo ? 'Ativo' : 'Inativo';
  }
}

