package com.example.mp_s27030.Model;

import com.example.mp_s27030.util.ObjectPlus;

/**
 * Problem class represents a problem in the system.
 * It contains a problem ID, topic, body, and an association with a manager.
 * It provides methods to manage its state and relationships with other objects.
 */
public class Problem extends ObjectPlus {
    private String problemId;
    private String topic;
    private String body;
    private Manager manager;

    /**
     * Constructor for Problem class.
     * Initializes the problem with a problem ID, topic, and body.
     *
     * @param problemId the unique identifier for the problem
     * @param topic     the topic of the problem
     * @param body      the body of the problem
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Problem(String problemId, String topic, String body) {
        try {
            setProblemId(problemId);
            setTopic(topic);
            setBody(body);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            removeObjectFromExtension();
            throw e;
        }
    }

    /**
     * Returns the topic of the problem.
     *
     * @return the topic as a String
     */
    public String getTopic() {
        return topic;
    }

    /**
     * Sets the topic for the problem.
     *
     * @param topic the topic to set; must not be null or empty
     * @throws IllegalArgumentException if topic is null or empty
     */
    public void setTopic(String topic) {
        if (topic == null || topic.isBlank()) {
            throw new IllegalArgumentException("Topic cannot be empty");
        }
        this.topic = topic;
    }

    /**
     * Returns the unique identifier for the problem.
     *
     * @return the problem ID as a String
     */
    public String getProblemId() {
        return problemId;
    }

    /**
     * Sets the unique identifier for the problem.
     *
     * @param problemId the problem ID to set; must not be null or empty
     * @throws IllegalArgumentException if problemId is null or empty
     */
    public void setProblemId(String problemId) {
        if (problemId == null || problemId.isBlank()) {
            throw new IllegalArgumentException("Problem ID cannot be empty");
        }
        this.problemId = problemId;
    }

    /**
     * Returns the manager associated with this problem.
     *
     * @return the Manager object, or null if not associated
     */
    public Manager getManager() {
        return manager;
    }

    /**
     * Returns the body of the problem.
     *
     * @return the body as a String
     */
    public String getBody() {
        return body;
    }

    /**
     * Sets the body for the problem.
     *
     * @param body the body of the problem; must not be null or empty
     * @throws IllegalArgumentException if the body is null or empty
     */
    public void setBody(String body) {
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException("Body cannot be empty");
        }
        this.body = body;
    }

    /**
     * Removes the association with the manager and cleans up the object.
     * This method is called when the object is removed from the extension.
     * It ensures that the manager no longer references this problem.
     */
    @Override
    public void removeObjectFromExtension() {
        if (manager != null) {
            manager.removeProblemSolved(this);
            manager = null;
        }
        super.removeObjectFromExtension();
    }

    /**
     * Removes the association with the manager.
     * If the manager is not null, it removes this problem from the manager's list of solved problems.
     */
    public void removeManager() {
        if (manager != null) {
            manager.removeProblemSolved(this);
            manager = null;
        }
    }

    /**
     * Sets the manager for this problem.
     * If the manager is not already associated with this problem, it adds this problem to the manager's list of solved problems.
     *
     * @param manager the Manager object to set; must not be null
     * @throws IllegalArgumentException if the manager is null
     */
    public void setManager(Manager manager) {
        if (manager == null || this.manager != manager) {
            this.manager = manager;
            manager.addProblemSolved(this);
        }
    }
}
