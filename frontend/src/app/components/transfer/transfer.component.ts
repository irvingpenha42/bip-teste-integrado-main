import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Router } from '@angular/router';
import { BeneficioService } from '../../services/beneficio.service';
import { NotificationService } from '../../services/notification.service';
import { Beneficio, TransferRequest } from '../../models/beneficio';

@Component({
  selector: 'app-transfer',
  templateUrl: './transfer.component.html',
  styleUrls: ['./transfer.component.css']
})
export class TransferComponent implements OnInit {

  form!: FormGroup;
  beneficiarios: Beneficio[] = [];
  loading = false;
  submitting = false;
  error: string | null = null;
  saldoOrigem: number | null = null;

  constructor(
    private beneficioService: BeneficioService,
    private notificationService: NotificationService,
    private formBuilder: FormBuilder,
    private router: Router
  ) {
    this.initForm();
  }

  ngOnInit(): void {
    this.carregarBeneficiarios();
  }

  /**
   * Inicializar formulário
   */
  private initForm(): void {
    this.form = this.formBuilder.group({
      fromId: ['', Validators.required],
      toId: ['', Validators.required],
      amount: ['', [Validators.required, Validators.min(0.01)]]
    });

    // Atualizar saldo ao alterar origem
    this.form.get('fromId')?.valueChanges.subscribe((id) => {
      if (id) {
        const beneficio = this.beneficiarios.find(b => b.id === parseInt(id));
        this.saldoOrigem = beneficio?.valor ?? null;
      }
    });
  }

  /**
   * Carregar lista de beneficiários
   */
  private carregarBeneficiarios(): void {
    this.loading = true;
    this.beneficioService.listarTodos().subscribe({
      next: (dados) => {
        this.beneficiarios = dados.filter(b => b.ativo);
        this.loading = false;

        if (this.beneficiarios.length === 0) {
          this.notificationService.warning('Nenhum beneficiário ativo disponível');
        }
      },
      error: (erro) => {
        this.error = 'Erro ao carregar beneficiários: ' + erro.message;
        this.notificationService.error(this.error);
        this.loading = false;
      }
    });
  }

  /**
   * Submeter transferência
   */
  onSubmit(): void {
    if (this.form.invalid) {
      this.notificationService.warning('Formulário inválido. Verifique os campos.');
      return;
    }

    const fromId = this.form.get('fromId')?.value;
    const toId = this.form.get('toId')?.value;

    if (fromId === toId) {
      this.notificationService.error('Origem e destino não podem ser iguais');
      return;
    }

    this.submitting = true;
    this.error = null;

    const request: TransferRequest = {
      fromId: parseInt(fromId),
      toId: parseInt(toId),
      amount: parseFloat(this.form.get('amount')?.value)
    };

    this.beneficioService.transferir(request).subscribe({
      next: () => {
        this.notificationService.success('Transferência realizada com sucesso!');
        setTimeout(() => {
          this.router.navigate(['/beneficios']);
        }, 1500);
        this.submitting = false;
      },
      error: (erro) => {
        this.error = 'Erro na transferência: ' + erro.message;
        this.notificationService.error(this.error);
        this.submitting = false;
      }
    });
  }

  /**
   * Cancelar e voltar
   */
  cancelar(): void {
    this.router.navigate(['/beneficios']);
  }

  /**
   * Getters para validação
   */
  get fromId() {
    return this.form.get('fromId');
  }

  get toId() {
    return this.form.get('toId');
  }

  get amount() {
    return this.form.get('amount');
  }

  /**
   * Verificar se campo tem erro
   */
  hasError(fieldName: string, errorName: string): boolean {
    const field = this.form.get(fieldName);
    return !!(field && field.hasError(errorName) && (field.dirty || field.touched));
  }

  /**
   * Verificar se saldo é insuficiente
   */
  isSaldoInsuficiente(): boolean {
    if (!this.saldoOrigem) return false;
    const amount = this.form.get('amount')?.value;
    return amount > this.saldoOrigem;
  }

  /**
   * Formatar valor
   */
  formatarValor(valor: number): string {
    return new Intl.NumberFormat('pt-BR', {
      style: 'currency',
      currency: 'BRL'
    }).format(valor);
  }

  /**
   * Obter nome do beneficiário por ID
   */
  getBeneficiarioNome(id: number | undefined): string {
    if (!id) return '';
    const beneficio = this.beneficiarios.find(b => b.id === id);
    return beneficio?.nome || '';
  }
}
