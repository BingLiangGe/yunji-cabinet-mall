package com.yunji.common.event.entity;

/**
 * @author : peter-zhu
 * @date : 2024/11/1 14:41
 * @description : TODO
 **/
public class EventData<T> {
    private String eventName;
    private String eventType;
    private String topicName;
    private String queueName;
    private T eventData;

    public EventData(String queueName, T eventData) {
        this.queueName = queueName;
        this.eventData = eventData;
    }

    public EventData(String eventName, String eventType, String topicName, T eventData) {
        this.eventName = eventName;
        this.eventType = eventType;
        this.topicName = topicName;
        this.eventData = eventData;
    }

    public String getQueueName() {
        return queueName;
    }

    public void setQueueName(String queueName) {
        this.queueName = queueName;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public T getEventData() {
        return eventData;
    }

    public void setEventData(T eventData) {
        this.eventData = eventData;
    }
}
