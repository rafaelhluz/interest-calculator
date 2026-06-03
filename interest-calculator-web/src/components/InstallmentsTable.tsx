import type { InstallmentResponse } from '../types/Loan'

interface Props {
  installments: InstallmentResponse[]
}

const formatDate = (date: string) => {
  const [year, month, day] = date.split('-')
  return `${day}/${month}/${year}`
}

const formatMoney = (value: number) => {
  return value.toLocaleString('pt-BR', {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2
  })
}

export function InstallmentsTable({ installments }: Props) {
  return (
    <div className="overflow-x-auto">
      <table className="w-full text-sm text-gray-700 border-collapse">
        <thead>
          <tr className="bg-blue-600 text-white">
            <th colSpan={3} className="px-3 py-2 text-center border border-blue-500">
              Empréstimo
            </th>
            <th colSpan={2} className="px-3 py-2 text-center border border-blue-500">
              Parcela
            </th>
            <th colSpan={2} className="px-3 py-2 text-center border border-blue-500">
              Principal
            </th>
            <th colSpan={3} className="px-3 py-2 text-center border border-blue-500">
              Juros
            </th>
          </tr>
          <tr className="bg-blue-50 text-blue-800 font-medium">
            <th className="px-3 py-2 text-left border border-gray-200 whitespace-nowrap">
              Data Competência
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Valor Empréstimo
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Saldo Devedor
            </th>
            <th className="px-3 py-2 text-center border border-gray-200 whitespace-nowrap">
              Consolidada
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Total
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Amortização
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Saldo
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Provisão
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Acumulado
            </th>
            <th className="px-3 py-2 text-right border border-gray-200 whitespace-nowrap">
              Pago
            </th>
          </tr>
        </thead>
        <tbody>
          {installments.map((row, index) => (
            <tr
              key={index}
              className={`
                border border-gray-200
                ${row.installmentNumber
                  ? 'bg-white font-medium'
                  : 'bg-gray-50'
                }
                hover:bg-blue-50 transition-colors
              `}
            >
              <td className="px-3 py-2 border border-gray-200 whitespace-nowrap">
                {formatDate(row.referenceDate)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {index === 0 ? formatMoney(row.principalBalance) : '0,00'}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.outstandingBalance)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-center whitespace-nowrap">
                {row.installmentNumber
                  ? (
                    <span className="bg-blue-100 text-blue-700 px-2 py-0.5 rounded-full text-xs font-medium">
                      {row.installmentNumber}/{row.totalInstallments}
                    </span>
                  )
                  : ''
                }
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.total)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.amortization)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.principalBalance)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.periodInterest)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.accruedInterest)}
              </td>
              <td className="px-3 py-2 border border-gray-200 text-right whitespace-nowrap">
                {formatMoney(row.paid)}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}