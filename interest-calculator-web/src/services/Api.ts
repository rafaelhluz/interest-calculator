import axios from 'axios'
import type { CreateLoanRequest, LoanCalculationResponse } from '../types/Loan'

const api = axios.create({
  baseURL: 'http://localhost:8080'
})

export const calculateLoan = async (
  request: CreateLoanRequest
): Promise<LoanCalculationResponse> => {
  const response = await api.post<LoanCalculationResponse>(
    '/api/loans/calculate',
    request
  )
  return response.data
}