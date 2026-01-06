export interface Beneficio {
  id?: number;
  nome: string;
  descricao: string;
  valor: number;
  ativo: boolean;
  version?: number;
}

export interface TransferRequest {
  fromId: number;
  toId: number;
  amount: number;
}

export interface ApiResponse<T> {
  data?: T;
  erro?: string;
  mensagem?: string;
}

