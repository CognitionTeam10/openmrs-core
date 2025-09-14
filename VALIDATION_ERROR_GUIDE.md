# OpenMRS Validation Error Display Guide

This guide explains how UI modules should properly display validation errors from OpenMRS core validation.

## Overview

OpenMRS core provides robust validation through validators like `DrugOrderValidator`, `SimpleDosingInstructions`, and `FreeTextDosingInstructions`. These validators generate error codes that are defined in `messages.properties` files.

## For UI Module Developers

### Accessing Validation Errors

Use the `ValidationErrorUtil` class to access validation errors in your controllers:

```java
import org.openmrs.web.util.ValidationErrorUtil;

// In your controller method
@RequestMapping(method = RequestMethod.POST)
public String submitDrugOrder(@ModelAttribute("drugOrder") DrugOrder drugOrder, 
                             BindingResult result, Model model) {
    
    // Validate the drug order
    new DrugOrderValidator().validate(drugOrder, result);
    
    if (result.hasErrors()) {
        // Add error messages to model for display
        model.addAttribute("quantityErrors", 
            ValidationErrorUtil.getFieldErrorMessages(result, "quantity"));
        model.addAttribute("doseErrors", 
            ValidationErrorUtil.getFieldErrorMessages(result, "dose"));
        model.addAttribute("globalErrors", 
            ValidationErrorUtil.getGlobalErrorMessages(result));
        
        return "drugOrderForm"; // Return to form with errors
    }
    
    // Process successful submission
    return "redirect:/success";
}
```

### Displaying Errors in JSP Templates

```jsp
<!-- Display field-specific errors -->
<c:if test="${not empty quantityErrors}">
    <div class="error-messages">
        <c:forEach items="${quantityErrors}" var="error">
            <span class="field-error">${error}</span>
        </c:forEach>
    </div>
</c:if>

<!-- Or use Spring form tags -->
<form:errors path="quantity" cssClass="field-error" />
```

### Common Drug Order Validation Errors

- `DrugOrder.error.quantityIsNullForOutPatient` - Quantity required for outpatient orders
- `DrugOrder.error.drugIsRequired` - Drug selection required
- `DrugOrder.error.doseIsNullForDosingTypeSimple` - Dose required for simple dosing
- `DrugOrder.error.routeIsNullForDosingTypeSimple` - Route required for simple dosing

### CSS Styling

Ensure your CSS includes styles for error display:

```css
.field-error {
    color: #d9534f;
    font-size: 0.875em;
    display: block;
    margin-top: 5px;
}

.error-messages {
    background-color: #f2dede;
    border: 1px solid #ebccd1;
    color: #a94442;
    padding: 10px;
    border-radius: 4px;
    margin-bottom: 15px;
}
```

## Testing Your Implementation

1. Create drug orders with missing required fields
2. Verify error messages appear in the UI
3. Check that messages are properly localized
4. Ensure errors don't persist after successful submission
