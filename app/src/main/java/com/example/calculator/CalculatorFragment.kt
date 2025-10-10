package com.example.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.view.children
import androidx.fragment.app.Fragment
import com.example.calculator.RPNLogic.RPNCalculator
import com.example.calculator.databinding.CalculatorFragmentBinding

class CalculatorFragment : Fragment() {

    private var _binding: CalculatorFragmentBinding? = null
    private val binding: CalculatorFragmentBinding
        get() = requireNotNull(_binding)


    private var output : TextView? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = CalculatorFragmentBinding
            .inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        output = binding.output

        for (child in binding.grid.children) {

            when (child.tag) {

                "number" -> {
                    child.setOnClickListener {
                    output?.append((child as Button).text)
                    }
                }

                "operation" -> {
                    child.setOnClickListener {
                        output?.append((child as Button).text)
                    }
                }

                "parenthesis" -> {
                    child.setOnClickListener {
                        if (output?.text?.isNotEmpty() == true) {
                            val expression : CharSequence = output?.text!!
                            val countOpens = expression.count { it == '(' }
                            val countCloses = expression.count { it == ')' }
                            if (expression.last().isDigit() && countOpens > countCloses){
                                output?.append(")")
                            }
                            else if (!expression.last().isDigit() && expression.last() != ')'){
                                output?.append("(")
                            }
                        }
                    }
                }

                "equal" -> {
                    child.setOnClickListener {
                        if (output?.text != null) {
                            val answer = RPNCalculator(output?.text.toString()).answer
                            output?.text = answer
                        }
                    }
                }

                "backspace" -> {
                    child.setOnClickListener {
                        val len = output?.text?.length
                        if (len != null && len != 0) {
                            output?.text = output?.text?.subSequence(0, len-1)
                        }
                    }
                }

                "clear" -> {
                    child.setOnClickListener {
                        output?.text = ""
                    }
                }
            }
        }

        super.onViewCreated(view, savedInstanceState)
    }
}
