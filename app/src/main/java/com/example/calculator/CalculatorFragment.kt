package com.example.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.TextView
import android.widget.Toast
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
                        addSymbol((child as Button).text)
                    }
                }

                "separator" -> {
                    child.setOnClickListener {
                        if (!output?.text.isNullOrEmpty()) {
                            val lastSymbol = output?.text!!.last()

                            if (lastSymbol.isDigit()) {
                                addSymbol(".")
                            }
                        }
                    }
                }

                "operation" -> {
                    child.setOnClickListener {
                        if (!output?.text.isNullOrEmpty()) {
                            val lastSymbol = output?.text!!.last()

                            if (lastSymbol.isDigit() || lastSymbol == ')') {
                                addSymbol((child as Button).text)
                            }
                            else if ((child as Button).text == "-" && lastSymbol == '('){
                                addSymbol(child.text)
                            }
                        }
                        else if ((child as Button).text == "-") {
                            addSymbol(child.text)
                        }
                    }
                }

                "parenthesis" -> {
                    child.setOnClickListener {
                        if (!output?.text.isNullOrEmpty()) {
                            val expression : CharSequence = output?.text!!
                            val lastSymbol = expression.last()
                            val opensCount = expression.count { it == '(' }
                            val closesCount = expression.count { it == ')' }

                            if (((lastSymbol.isDigit() || lastSymbol == ')')
                                        && opensCount > closesCount)){
                                addSymbol(")")
                            }
                            else if (!lastSymbol.isDigit() && lastSymbol != ')') {
                                addSymbol("(")
                            }
                        }
                        else {
                            addSymbol("(")
                        }
                    }
                }

                "equal" -> {
                    child.setOnClickListener {
                        try{
                            if (!output?.text.isNullOrEmpty()) {
                                val answer = RPNCalculator(output?.text.toString()).answer
                                if (answer == answer.toInt().toDouble()) {
                                    output?.text = answer.toInt().toString()
                                }
                                else {
                                    output?.text = answer.toString()
                                }
                            }
                        }
                        catch (e : Exception) {
                            Toast.makeText(context, "Произошла ошибка!", Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                }

                "backspace" -> {
                    child.setOnClickListener {
                        if (!output?.text.isNullOrEmpty()) {
                            val len = output?.text!!.length
                            output?.text = output?.text?.slice(0..<len-1)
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

    private fun addSymbol(symbol : CharSequence) {
        binding.output.append(symbol)
        binding.scroll.fullScroll(HorizontalScrollView.FOCUS_RIGHT)
    }

    override fun onDestroyView(){
        super.onDestroyView()
    }
}
