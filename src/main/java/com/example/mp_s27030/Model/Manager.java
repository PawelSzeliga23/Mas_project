package com.example.mp_s27030.Model;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Manager class represents a manager in the system.
 * It extends the Employee class and manages problems solved and orders approved.
 */
public class Manager extends Employee {
    private final TreeMap<String, Problem> problemsSolved = new TreeMap<>();
    private final List<Order> approvedOrders = new ArrayList<>();

    /**
     * Constructor for Manager class.
     * Initializes the manager with salary, employee ID, and employment date.
     *
     * @param salaryPerHour  the salary per hour of the manager
     * @param empID          the employee ID of the manager
     * @param employmentDate the employment date of the manager
     */
    public Manager(Float salaryPerHour, Integer empID, LocalDateTime employmentDate) {
        super(salaryPerHour, empID, employmentDate);
    }

    /**
     * Removes all associations between this manager and related entities.
     * <p>
     * This method performs the following actions:
     * <ul>
     *   <li>Iteratively removes this manager from all associated {@code Problem} instances in {@code problemsSolved}
     *       and removes each problem from the {@code problemsSolved} collection.</li>
     *   <li>Removes this manager from all {@code approvedOrders} by calling {@code removeManager()} on each order.</li>
     * </ul>
     * After execution, this manager will no longer be associated with any problems or approved orders.
     */
    @Override
    public void removeAssociations() {
        while (!problemsSolved.isEmpty()) {
            Problem problem = problemsSolved.firstEntry().getValue();
            problem.removeManager();
            removeProblemSolved(problem);
        }
        while (!approvedOrders.isEmpty()) {
            approvedOrders.get(0).removeManager();
        }
    }

    /**
     * Adds the specified order to the list of approved orders if it is not already present.
     * If the order is added, sets this manager as the order's manager.
     *
     * @param order the order to be added; must not be {@code null}
     * @throws IllegalArgumentException if the provided order is {@code null}
     */
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        } else if (approvedOrders.stream().noneMatch(o -> o.getOrderID().equals(order.getOrderID()))) {
            approvedOrders.add(order);
            order.setManager(this);
        }
    }

    /**
     * Removes the specified order from the list of approved orders if it exists.
     * Also dissociates this manager from the order by calling {@code order.removeManager()}.
     *
     * @param order the order to be removed from the approved orders list
     */
    public void removeOrder(Order order) {
        if (approvedOrders.contains(order)) {
            approvedOrders.remove(order);
            order.removeManager();
        }
    }

    /**
     * Removes this object from its extension, ensuring that all associations
     * related to this object are also removed beforehand. This method first
     * calls {@code removeAssociations()} to clean up any linked objects or
     * references, then delegates to the superclass implementation to complete
     * the removal process.
     *
     * @override
     */
    @Override
    public void removeObjectFromExtension() {
        removeAssociations();
        super.removeObjectFromExtension();
    }

    /**
     * Returns an unmodifiable view of the map containing problems solved by the manager.
     * The map's keys are problem identifiers, and the values are the corresponding {@link Problem} objects.
     * Modifications to the returned map are not permitted and will result in an {@code UnsupportedOperationException}.
     *
     * @return an unmodifiable map of problem identifiers to solved {@link Problem} instances
     */
    public Map<String, Problem> getProblemsSolved() {
        return Collections.unmodifiableMap(problemsSolved);
    }

    /**
     * Adds a solved problem to the manager's collection if it is not already present.
     * If the problem is added, sets this manager as the problem's manager.
     *
     * @param problem the {@link Problem} to add as solved
     */
    public void addProblemSolved(Problem problem) {
        if (!problemsSolved.containsKey(problem.getProblemId())) {
            problemsSolved.put(problem.getProblemId(), problem);
            problem.setManager(this);
        }
    }

    /**
     * Removes the specified problem from the list of problems solved by this manager.
     * If the problem exists in the collection, it is removed and the association between
     * the problem and this manager is cleared.
     *
     * @param problem the {@link Problem} to be removed from the solved problems list
     */
    public void removeProblemSolved(Problem problem) {
        if (problemsSolved.containsKey(problem.getProblemId())) {
            problemsSolved.remove(problem.getProblemId());
            problem.removeManager();
        }
    }

}
