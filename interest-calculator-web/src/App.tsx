import { useState } from 'react'
import { LoanForm } from './components/LoanForm'
import { InstallmentsTable } from './components/InstallmentsTable'
import { calculateLoan } from './services/Api'
import type { CreateLoanRequest, LoanCalculationResponse } from './types/Loan'

export default function App() {
  const [loading, setLoading] = useState(false)
  const [result, setResult] = useState<LoanCalculationResponse | null>(null)
  const [error, setError] = useState<string | null>(null)

  const handleSubmit = async (data: CreateLoanRequest) => {
    try {
      setLoading(true)
      setError(null)
      const response = await calculateLoan(data)
      setResult(response)
    } catch (err) {
      setError('Erro ao calcular. Verifique se o backend está rodando.')
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="min-h-screen bg-gray-50">
      <div className="max-w-screen-xl mx-auto px-4 py-8">

        <div className="mb-8">
          <h1 className="text-2xl font-bold text-gray-800">
            Calculadora de Empréstimos
          </h1>
          <p className="text-gray-500 text-sm mt-1">
            Preencha os campos abaixo para calcular as parcelas
          </p>
        </div>

        <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6 mb-8">
          <LoanForm onSubmit={handleSubmit} loading={loading} />
        </div>

        {error && (
          <div className="bg-red-50 border border-red-200 text-red-700 px-4 py-3 rounded-lg mb-6">
            {error}
          </div>
        )}

        {result && (
          <div className="bg-white rounded-xl shadow-sm border border-gray-200 p-6">
            <h2 className="text-lg font-semibold text-gray-700 mb-4">
              Resultado do Cálculo
            </h2>
            <InstallmentsTable installments={result.installments} />
          </div>
        )}

      </div>
    </div>
  )
}