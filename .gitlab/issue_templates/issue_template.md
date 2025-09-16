## Requirements
> Requirements that have to be created in order for an issue is considered to be completed.
> Do not make this too technical, this is usually considered to be aimed at the Product Owner.

- `Summary/End goal:` Short description of user story.
- Second Criteria
- Third Criteria (etc.)

## Tasks
> Functional requirements the product has to have -- guidelines for the programmer.

<details>
<summary>

* [ ] **_Example big requirements, dropdown._**

</summary>

- [ ] Example of the addresses that are communicated with for this issue -- [http://localhost:5173/users/login] - (http://localhost:8080/users/login)
- [ ] Example additional tasks.

</details>

- [ ] Example smaller task.

## Definition of Done
> Checklist to see if all decided on requirements are met. 

<details>
<summary>


- [ ] Yet to be decided on, template will be updated once this has been discussed

</summary>
</details>

## Happy Path
> Happy paths show the desired outcomes following a users actions, and assume a user behaves according to the developers or PO's plan. These scenarios and steps are numbered.

1. The user navigates to an address.
2. A form appears in the page.
3. The user interacts with the text box element of the form.
4. The user successfully submits the form and sees confirmation that the submission was successful.

## Unhappy Path
> Unhappy paths show the undesired user flow. These split off as alternative actions of the happy path actions and are linked.

Example of an alternative outcome of Happy Path "The user navigates to an address"

1A. This page does not exist.
- In this case, return 404 Not Found terug and navigate user to the 404 page.

1B. User doesn't have access to the page.
- Return 403 Forbidden and navigate user to the 404 page.

4A. The form is incomplete /invalid.
-  Return 400 Bad Request with recommended / required changes.

## Testing
> Required tests.
> Explain what the test goal is, what kind of test it is & what data is required for the test. Document the expected result.
> Example test types: Unit-, Integration-, E2E-, Regression-, Monkey-, Acceptance-Test.

| Test ID | Goal | Type | Input | Results |
|---------|------|------|-------|---------|
| 1       | ...  | ...  | ...   | ...     |
| 2       | ...  | ...  | ...   | ...     |

## Constraints
> Constraints are usually also mentioned in the wiki, e.g. (programming)language, frameworks, middleware, etc.
> Also contains all factors that are of influence on the assigned weight.

| Time | Costs | Scope |
|------|-------|-------|
| ...  | ...   | ...   |

## Data
> Data the back-end issue communicates with the front-end and the other way around.
> This might relate to multiple endpoints. Document this for consistency throughout the project.

#### Incoming data
Endpoint: 'https://localhost:3000/products/add'
Expected information (including the JWT token):
`{
"productId": 37, // int - ID of the product.
"count": 1, // int - amount of times the product has been added.
}`
#### Outgoing data
Endpoint: 'https://localhost:3000/products/add'
Expected returned data:
`{
"added": true, // boolean - check if product has been added (successfully).
"recommend": [127,02,32], // int array - other products the customer might be interested in, by product ID.
}`
## Sources
> Sources used in making the page. For example sources used to come to a specific solution in code or the page design.

