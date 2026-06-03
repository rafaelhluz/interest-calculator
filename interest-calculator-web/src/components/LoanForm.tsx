import { useState } from 'react'
import type { CreateLoanRequest } from '../types/Loan'

interface Props {
  onSubmit: (data: CreateLoanRequest) => void
  loading: boolean
}

export function LoanForm({ onSubmit, loading }: Props) {
  const [form, setForm] = useState<CreateLoanRequest>({
    startDate: '',
    endDate: '',
    firstPaymentDate: '',
    loanAmount: 0,
    interestRate: 0
  })

  const [errors, setErrors] = useState<string[]>([])

  const validate = (): boolean => {
    const erros: string[] = []

    if (!form.startDate) erros.push('Data inicial é obrigatória')
    if (!form.endDate) erros.push('Data final é obrigatória')
    if (!form.firstPaymentDate) erros.push('Primeiro pagamento é obrigatório')
    if (!form.loanAmount || form.loanAmount <= 0) erros.push('Valor do empréstimo é obrigatório')
    if (!form.interestRate || form.interestRate <= 0) erros.push('Taxa de juros é obrigatória')

    if (form.startDate && form.endDate && form.endDate <= form.startDate) {
      erros.push('Data final deve ser maior que a data inicial')
    }

    if (form.firstPaymentDate && form.startDate && form.endDate) {
      if (form.firstPaymentDate <= form.startDate) {
        erros.push('Primeiro pagamento deve ser maior que a data inicial')
      }
      if (form.firstPaymentDate >= form.endDate) {
        erros.push('Primeiro pagamento deve ser menor que a data final')
      }
    }

    setErrors(erros)
    return erros.length === 0
  }

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const { name, value } = e.target
    setForm(prev => ({
      ...prev,
      [name]: name === 'loanAmount' || name === 'interestRate'
        ? Number(value)
        : value
    }))
  }

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault()
    if (validate()) onSubmit(form)
  }

  const isValid =
    form.startDate &&
    form.endDate &&
    form.firstPaymentDate &&
    form.loanAmount > 0 &&
    form.interestRate > 0

  const inputClass = `
    w-full border border-gray-300 rounded-lg px-3 py-2 text-sm
    focus:outline-none focus:ring-2 focus:ring-blue-500 focus:border-transparent
    bg-white text-gray-800
  `

  const labelClass = 'block text-sm font-medium text-gray-600 mb-1'

  return (
    <form onSubmit={handleSubmit}>
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-5 gap-4">

        <div>
          <label className={labelClass}>Data Inicial</label>
          <input
            type="date"
            name="startDate"
            value={form.startDate}
            onChange={handleChange}
            className={inputClass}
          />
        </div>

        <div>
          <label className={labelClass}>Data Final</label>
          <input
            type="date"
            name="endDate"
            value={form.endDate}
            onChange={handleChange}
            className={inputClass}
          />
        </div>

        <div>
          <label className={labelClass}>Primeiro Pagamento</label>
          <input
            type="date"
            name="firstPaymentDate"
            value={form.firstPaymentDate}
            onChange={handleChange}
            className={inputClass}
          />
        </div>

        <div>
          <label className={labelClass}>Valor do Empréstimo</label>
          <input
            type="number"
            name="loanAmount"
            value={form.loanAmount || ''}
            onChange={handleChange}
            min="0"
            placeholder="0,00"
            className={inputClass}
          />
        </div>

        <div>
          <label className={labelClass}>Taxa de Juros (%)</label>
          <input
            type="number"
            name="interestRate"
            value={form.interestRate || ''}
            onChange={handleChange}
            min="0"
            step="0.1"
            placeholder="0,0"
            className={inputClass}
          />
        </div>

      </div>

      {errors.length > 0 && (
        <div className="mt-4 bg-red-50 border border-red-200 rounded-lg p-3">
          <ul className="list-disc list-inside space-y-1">
            {errors.map((erro, i) => (
              <li key={i} className="text-red-600 text-sm">{erro}</li>
            ))}
          </ul>
        </div>
      )}

      <div className="mt-4 flex justify-end">
        <button
          type="submit"
          disabled={!isValid || loading}
          className="
            bg-blue-600 hover:bg-blue-700 text-white font-medium
            px-6 py-2 rounded-lg text-sm transition-colors
            disabled:opacity-50 disabled:cursor-not-allowed
          "
        >
          {loading ? (
            <span className="flex items-center gap-2">
              <svg className="animate-spin h-4 w-4" viewBox="0 0 24 24" fill="none">
                <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"/>
                <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8v8z"/>
              </svg>
              Calculando...
            </span>
          ) : 'Calcular'}
        </button>
      </div>
    </form>
  )
}