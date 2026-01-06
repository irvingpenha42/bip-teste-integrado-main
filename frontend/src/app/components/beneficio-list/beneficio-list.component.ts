import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { BeneficioService } from '../../services/beneficio.service';
import { NotificationService } from '../../services/notification.service';
import { Beneficio } from '../../models/beneficio';

@Component({
  selector: 'app-beneficio-list',
  templateUrl: './beneficio-list.component.html',
  styleUrls: ['./beneficio-list.component.css']
})
export class BeneficioListComponent implements OnInit {

  beneficios: Beneficio[] = [];
  loading = false;
  error: string | null = null;

  constructor(
    private beneficioService: BeneficioService,
    private notificationService: NotificationService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.carregarBeneficiarios();
  }

  /**
   * Carregar lista de beneficiários
   */
  carregarBeneficiarios(): void {
    this.loading = true;
    this.error = null;

    this.beneficioService.listarTodos().subscribe({
      next: (dados) => {
        this.beneficios = dados;
        this.loading = false;
      },
      error: (erro) => {
        this.error = erro.message;
        this.notificationService.error('Erro ao carregar beneficiários: ' + erro.message);
        this.loading = false;
      }
    });
  }

  /**
   * Navegar para detalhes do beneficiário
   */
  verDetalhes(id: number | undefined): void {
    if (id) {
      this.router.navigate(['/beneficios', id]);
    }
  }

  /**
   * Navegar para editar beneficiário
   */
  editar(id: number | undefined): void {
    if (id) {
      this.router.navigate(['/beneficios', id, 'editar']);
    }
  }

  /**
   * Deletar beneficiário
   */
  deletar(id: number | undefined): void {
    if (!id) return;

    if (confirm('Tem certeza que deseja deletar este beneficiário?')) {
      this.beneficioService.deletar(id).subscribe({
        next: () => {
          this.notificationService.success('Beneficiário deletado com sucesso');
          this.carregarBeneficiarios();
        },
        error: (erro) => {
          this.notificationService.error('Erro ao deletar: ' + erro.message);
        }
      });
    }
  }

  /**
   * Navegar para criar novo beneficiário
   */
  novobeneficio(): void {
    this.router.navigate(['/beneficios/novo']);
  }

  /**
   * Navegar para transferência
   */
  transferir(): void {
    this.router.navigate(['/transferencia']);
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
   * Obter classe CSS para status ativo/inativo
   */
  getStatusClass(ativo: boolean): string {
    return ativo ? 'badge-success' : 'badge-danger';
  }

  /**
   * Obter texto do status
   */
  getStatusText(ativo: boolean): string {
    return ativo ? 'Ativo' : 'Inativo';
  }
}
