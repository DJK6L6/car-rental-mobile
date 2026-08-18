package com.driveway.mobile.rentalapp.ui.components.filter

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.driveway.mobile.rentalapp.R
import com.driveway.mobile.rentalapp.ui.theme.DriveWayTheme
import com.driveway.mobile.rentalapp.viewmodel.LocalisationViewModel

@Composable
fun FilterPanel(
    viewModel: LocalisationViewModel,
    onConfirm: () -> Unit,
    onClose: () -> Unit
) {
    val filters = viewModel.filters
    val selectedOptions = viewModel.selectedOptions.value

    val yearRange by viewModel.yearRange
    val priceRange by viewModel.priceRange

    Box(
        modifier = Modifier.padding(16.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    stringResource(R.string.filters),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                )

                Spacer(modifier = Modifier.weight(1f))

                IconButton(
                    onClick = onClose,
                    modifier = Modifier.size(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = stringResource(R.string.close),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            filters.forEach { (key, titleRes, optionsRes) ->
                val title = stringResource(titleRes)
                val options = stringArrayResource(optionsRes).toList()

                FilterListWithCheckbox(
                    title = title,
                    options = options,
                    selectedOptions = selectedOptions[key] ?: emptySet(),
                    onOptionSelected = { option, isChecked ->
                        viewModel.updateFilterOption(key, option, isChecked)
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            RangeValueFilter(
                label = stringResource(R.string.year),
                valueRange = 2010f..2025f,
                initialValue = yearRange,
                valueFormatter = { range -> "${range.start.toInt()} - ${range.endInclusive.toInt()}" },
                onValueChange = { newRange ->
                    viewModel.updateYearRange(newRange)
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            RangeValueFilter(
                label = stringResource(R.string.rental_price),
                valueRange = 50f..500f,
                initialValue = priceRange,
                valueFormatter = { range -> "${range.start.toInt()} - ${range.endInclusive.toInt()} PLN" },
                onValueChange = { newRange ->
                    viewModel.updatePriceRange(newRange)
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onConfirm,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(8.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(stringResource(R.string.confirm), fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun FilterListWithCheckbox(
    title: String,
    options: List<String>,
    selectedOptions: Set<String>,
    onOptionSelected: (String, Boolean) -> Unit
) {
    var isExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        TextButton(
            onClick = { isExpanded = !isExpanded },
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(0.dp),
            colors = ButtonDefaults.textButtonColors(
                contentColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = title,
                fontSize = 14.sp,
            )

            Spacer(modifier = Modifier.weight(1f))

            if (selectedOptions.isNotEmpty()) {
                Text(
                    text = selectedOptions.joinToString(", "),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(end = 8.dp)
                )
            }

            Icon(
                imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }

        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically(),
            exit = shrinkVertically()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(options) { option ->
                    val isChecked = selectedOptions.contains(option)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onOptionSelected(option, !isChecked)
                            },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { checked -> onOptionSelected(option, checked) },
                            modifier = Modifier
                                .height(36.dp)
                                .aspectRatio(1f),
                            colors = CheckboxDefaults.colors(
                                checkedColor = MaterialTheme.colorScheme.primary,
                                uncheckedColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                checkmarkColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )

                        Text(
                            option,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FilterPanelPreview() {
    val viewModel = remember { LocalisationViewModel() }

    LaunchedEffect(Unit) {
        viewModel.selectedOptions.value = mapOf(
            "vehicle_type" to setOf("Sedan"),
            "brand" to setOf("Ford", "Toyota")
        )
    }

    DriveWayTheme {
        FilterPanel(
            viewModel = viewModel,
            onConfirm = {},
            onClose = {}
        )
    }
}
