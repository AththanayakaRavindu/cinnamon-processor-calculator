package com.cinnamonprocessor.calculator

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.textfield.TextInputEditText
import java.text.NumberFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    // Step indicators
    private var currentStep = 1

    // Cinnamon type input fields
    private lateinit var c4Weight: TextInputEditText
    private lateinit var c4Price: TextInputEditText
    private lateinit var c4Tar: TextInputEditText

    private lateinit var c5Weight: TextInputEditText
    private lateinit var c5Price: TextInputEditText
    private lateinit var c5Tar: TextInputEditText

    private lateinit var h1Weight: TextInputEditText
    private lateinit var h1Price: TextInputEditText
    private lateinit var h1Tar: TextInputEditText

    private lateinit var h2Weight: TextInputEditText
    private lateinit var h2Price: TextInputEditText
    private lateinit var h2Tar: TextInputEditText

    // Expense fields
    private lateinit var foodExpense: TextInputEditText
    private lateinit var coconutExpense: TextInputEditText
    private lateinit var billsExpense: TextInputEditText
    private lateinit var transportExpense: TextInputEditText
    private lateinit var othersExpense: TextInputEditText

    // Team configuration
    private lateinit var teamSizeInput: TextInputEditText
    private lateinit var debtInputsContainer: LinearLayout
    private val debtInputs = mutableListOf<Pair<TextInputEditText, TextInputEditText>>()

    // Step containers
    private lateinit var step1Card: CardView
    private lateinit var step2Card: CardView
    private lateinit var step3Card: CardView
    private lateinit var step4Card: CardView

    // Buttons
    private lateinit var calculateStep1Btn: Button
    private lateinit var calculateStep2Btn: Button
    private lateinit var generateTeamBtn: Button
    private lateinit var calculateFinalBtn: Button
    private lateinit var resetBtn: Button

    // Result displays
    private lateinit var step1Results: TextView
    private lateinit var step2Results: TextView
    private lateinit var step3Results: TextView
    private lateinit var step4Results: TextView

    // Calculation results storage
    private var totalPrice = 0.0
    private var teamShare = 0.0
    private var moneyLeft = 0.0
    private var perPersonShare = 0.0

    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale("en", "LK"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initializeViews()
        setupListeners()
    }

    private fun initializeViews() {
        // Step 1: Cinnamon inputs
        c4Weight = findViewById(R.id.c4_weight)
        c4Price = findViewById(R.id.c4_price)
        c4Tar = findViewById(R.id.c4_tar)

        c5Weight = findViewById(R.id.c5_weight)
        c5Price = findViewById(R.id.c5_price)
        c5Tar = findViewById(R.id.c5_tar)

        h1Weight = findViewById(R.id.h1_weight)
        h1Price = findViewById(R.id.h1_price)
        h1Tar = findViewById(R.id.h1_tar)

        h2Weight = findViewById(R.id.h2_weight)
        h2Price = findViewById(R.id.h2_price)
        h2Tar = findViewById(R.id.h2_tar)

        // Step 2: Expense inputs
        foodExpense = findViewById(R.id.food_expense)
        coconutExpense = findViewById(R.id.coconut_expense)
        billsExpense = findViewById(R.id.bills_expense)
        transportExpense = findViewById(R.id.transport_expense)
        othersExpense = findViewById(R.id.others_expense)

        // Step 3: Team configuration
        teamSizeInput = findViewById(R.id.team_size_input)
        debtInputsContainer = findViewById(R.id.debt_inputs_container)

        // Step containers
        step1Card = findViewById(R.id.step1_card)
        step2Card = findViewById(R.id.step2_card)
        step3Card = findViewById(R.id.step3_card)
        step4Card = findViewById(R.id.step4_card)

        // Buttons
        calculateStep1Btn = findViewById(R.id.calculate_step1_btn)
        calculateStep2Btn = findViewById(R.id.calculate_step2_btn)
        generateTeamBtn = findViewById(R.id.generate_team_btn)
        calculateFinalBtn = findViewById(R.id.calculate_final_btn)
        resetBtn = findViewById(R.id.reset_btn)

        // Results
        step1Results = findViewById(R.id.step1_results)
        step2Results = findViewById(R.id.step2_results)
        step3Results = findViewById(R.id.step3_results)
        step4Results = findViewById(R.id.step4_results)

        // Initially hide steps 2, 3, 4
        step2Card.visibility = View.GONE
        step3Card.visibility = View.GONE
        step4Card.visibility = View.GONE
    }

    private fun setupListeners() {
        calculateStep1Btn.setOnClickListener {
            calculateStep1()
        }

        calculateStep2Btn.setOnClickListener {
            calculateStep2()
        }

        generateTeamBtn.setOnClickListener {
            generateTeamMembers()
        }

        calculateFinalBtn.setOnClickListener {
            calculateFinalDistribution()
        }

        resetBtn.setOnClickListener {
            resetCalculator()
        }
    }

    private fun calculateStep1() {
        try {
            // Calculate C4
            val c4W = c4Weight.text.toString().toDoubleOrNull() ?: 0.0
            val c4P = c4Price.text.toString().toDoubleOrNull() ?: 0.0
            val c4T = c4Tar.text.toString().toDoubleOrNull() ?: 0.0
            val c4Value = c4P * (c4W - c4T)

            // Calculate C5
            val c5W = c5Weight.text.toString().toDoubleOrNull() ?: 0.0
            val c5P = c5Price.text.toString().toDoubleOrNull() ?: 0.0
            val c5T = c5Tar.text.toString().toDoubleOrNull() ?: 0.0
            val c5Value = c5P * (c5W - c5T)

            // Calculate H1
            val h1W = h1Weight.text.toString().toDoubleOrNull() ?: 0.0
            val h1P = h1Price.text.toString().toDoubleOrNull() ?: 0.0
            val h1T = h1Tar.text.toString().toDoubleOrNull() ?: 0.0
            val h1Value = h1P * (h1W - h1T)

            // Calculate H2
            val h2W = h2Weight.text.toString().toDoubleOrNull() ?: 0.0
            val h2P = h2Price.text.toString().toDoubleOrNull() ?: 0.0
            val h2T = h2Tar.text.toString().toDoubleOrNull() ?: 0.0
            val h2Value = h2P * (h2W - h2T)

            // Total calculations
            totalPrice = c4Value + c5Value + h1Value + h2Value
            val after15Percent = totalPrice * 0.85
            teamShare = after15Percent / 2

            // Display results
            val resultText = StringBuilder()
            resultText.append("Cinnamon Values:\n")
            resultText.append("C4: ${formatCurrency(c4Value)}\n")
            resultText.append("C5: ${formatCurrency(c5Value)}\n")
            resultText.append("H1: ${formatCurrency(h1Value)}\n")
            resultText.append("H2: ${formatCurrency(h2Value)}\n\n")
            resultText.append("Total Price: ${formatCurrency(totalPrice)}\n")
            resultText.append("After 15% Deduction: ${formatCurrency(after15Percent)}\n")
            resultText.append("Team Share (÷2): ${formatCurrency(teamShare)}")

            step1Results.text = resultText.toString()
            step1Results.visibility = View.VISIBLE

            // Show step 2
            step2Card.visibility = View.VISIBLE

        } catch (e: Exception) {
            Toast.makeText(this, "Error in calculation: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun calculateStep2() {
        try {
            val food = foodExpense.text.toString().toDoubleOrNull() ?: 0.0
            val coconut = coconutExpense.text.toString().toDoubleOrNull() ?: 0.0
            val bills = billsExpense.text.toString().toDoubleOrNull() ?: 0.0
            val transport = transportExpense.text.toString().toDoubleOrNull() ?: 0.0
            val others = othersExpense.text.toString().toDoubleOrNull() ?: 0.0

            val totalExpenses = food + coconut + bills + transport + others
            moneyLeft = teamShare - totalExpenses

            val resultText = StringBuilder()
            resultText.append("Expenses Breakdown:\n")
            resultText.append("Food: ${formatCurrency(food)}\n")
            resultText.append("Coconut: ${formatCurrency(coconut)}\n")
            resultText.append("Bills: ${formatCurrency(bills)}\n")
            resultText.append("Transport: ${formatCurrency(transport)}\n")
            resultText.append("Others: ${formatCurrency(others)}\n\n")
            resultText.append("Total Expenses: ${formatCurrency(totalExpenses)}\n")
            resultText.append("Team Share: ${formatCurrency(teamShare)}\n")
            resultText.append("Money Left: ${formatCurrency(moneyLeft)}")

            step2Results.text = resultText.toString()
            step2Results.visibility = View.VISIBLE

            // Show step 3
            step3Card.visibility = View.VISIBLE

        } catch (e: Exception) {
            Toast.makeText(this, "Error in calculation: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun generateTeamMembers() {
        try {
            val teamSize = teamSizeInput.text.toString().toIntOrNull()

            if (teamSize == null || teamSize <= 0) {
                Toast.makeText(this, "Please enter a valid team size", Toast.LENGTH_SHORT).show()
                return
            }

            // Clear existing inputs
            debtInputsContainer.removeAllViews()
            debtInputs.clear()

            // Calculate per person share
            perPersonShare = moneyLeft / teamSize

            // Generate input fields for each team member
            for (i in 1..teamSize) {
                val memberLayout = layoutInflater.inflate(R.layout.team_member_item, debtInputsContainer, false)

                val memberNumber = memberLayout.findViewById<TextView>(R.id.member_number)
                val nameInput = memberLayout.findViewById<TextInputEditText>(R.id.member_name)
                val debtInput = memberLayout.findViewById<TextInputEditText>(R.id.member_debt)

                memberNumber.text = "Member $i"
                nameInput.hint = "Name (optional)"
                debtInput.hint = "Debt amount"

                debtInputs.add(Pair(nameInput, debtInput))
                debtInputsContainer.addView(memberLayout)
            }

            val resultText = "Per Person Share: ${formatCurrency(perPersonShare)}\n" +
                    "Team Size: $teamSize members"

            step3Results.text = resultText
            step3Results.visibility = View.VISIBLE

            // Show step 4
            step4Card.visibility = View.VISIBLE

        } catch (e: Exception) {
            Toast.makeText(this, "Error generating team: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun calculateFinalDistribution() {
        try {
            val resultText = StringBuilder()
            resultText.append("Final Distribution:\n")
            resultText.append("━━━━━━━━━━━━━━━━━━━━\n\n")

            var totalDistributed = 0.0

            for ((index, inputs) in debtInputs.withIndex()) {
                val name = inputs.first.text.toString().trim()
                val debt = inputs.second.text.toString().toDoubleOrNull() ?: 0.0
                val takeHome = perPersonShare - debt

                totalDistributed += takeHome

                val memberName = if (name.isEmpty()) "Member ${index + 1}" else name

                resultText.append("$memberName\n")
                resultText.append("Share: ${formatCurrency(perPersonShare)}\n")
                if (debt > 0) {
                    resultText.append("Debt: ${formatCurrency(debt)}\n")
                }
                resultText.append("Take Home: ${formatCurrency(takeHome)}\n\n")
            }

            resultText.append("━━━━━━━━━━━━━━━━━━━━\n")
            resultText.append("Total Distributed: ${formatCurrency(totalDistributed)}")

            step4Results.text = resultText.toString()
            step4Results.visibility = View.VISIBLE

        } catch (e: Exception) {
            Toast.makeText(this, "Error in final calculation: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun resetCalculator() {
        // Reset all values
        totalPrice = 0.0
        teamShare = 0.0
        moneyLeft = 0.0
        perPersonShare = 0.0

        // Clear all inputs
        c4Weight.text?.clear()
        c4Price.text?.clear()
        c4Tar.text?.clear()
        c5Weight.text?.clear()
        c5Price.text?.clear()
        c5Tar.text?.clear()
        h1Weight.text?.clear()
        h1Price.text?.clear()
        h1Tar.text?.clear()
        h2Weight.text?.clear()
        h2Price.text?.clear()
        h2Tar.text?.clear()

        foodExpense.text?.clear()
        coconutExpense.text?.clear()
        billsExpense.text?.clear()
        transportExpense.text?.clear()
        othersExpense.text?.clear()

        teamSizeInput.text?.clear()
        debtInputsContainer.removeAllViews()
        debtInputs.clear()

        // Hide results
        step1Results.visibility = View.GONE
        step2Results.visibility = View.GONE
        step3Results.visibility = View.GONE
        step4Results.visibility = View.GONE

        // Hide steps 2, 3, 4
        step2Card.visibility = View.GONE
        step3Card.visibility = View.GONE
        step4Card.visibility = View.GONE

        Toast.makeText(this, "Calculator reset", Toast.LENGTH_SHORT).show()
    }

    private fun formatCurrency(amount: Double): String {
        return String.format("Rs. %.2f", amount)
    }
}
