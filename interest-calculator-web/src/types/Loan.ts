export interface CreateLoanRequest {
  startDate: string
  endDate: string
  firstPaymentDate: string
  loanAmount: number
  interestRate: number
}

export interface InstallmentResponse {
  referenceDate: string
  outstandingBalance: number
  installmentNumber: number | null
  totalInstallments: number | null
  total: number
  amortization: number
  principalBalance: number
  periodInterest: number
  accruedInterest: number
  paid: number
}

export interface LoanCalculationResponse {
  loanAmount: number
  installments: InstallmentResponse[]
}