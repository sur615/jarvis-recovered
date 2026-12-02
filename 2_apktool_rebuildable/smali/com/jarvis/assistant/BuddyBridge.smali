.class public final Lcom/jarvis/assistant/BuddyBridge;
.super Ljava/lang/Object;

# Bridge between Jarvis (service / accessibility) and the Baingan Buddy overlay page.
# Everything here is wrapped so that a failure can never crash Jarvis.

.field public static wv:Landroid/webkit/WebView;
.field public static lastPkg:Ljava/lang/String;
.field public static pw:Z
.field public static lastScrollAt:J
.field public static lastY:I

.method public static js(Ljava/lang/String;)V
    .locals 2

    sget-object v0, Lcom/jarvis/assistant/BuddyBridge;->wv:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/jarvis/assistant/BuddyBridge$R;

    invoke-direct {v1, v0, p0}, Lcom/jarvis/assistant/BuddyBridge$R;-><init>(Landroid/webkit/WebView;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public static state(Ljava/lang/String;)V
    .locals 3

    if-nez p0, :cond_0

    return-void

    :cond_0
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "window.Buddy&&Buddy.state('"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "')"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/jarvis/assistant/BuddyBridge;->js(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public static user(Ljava/lang/String;)V
    .locals 3

    if-nez p0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-static {p0}, Lorg/json/JSONObject;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "window.Buddy&&Buddy.say("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ",'user')"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/jarvis/assistant/BuddyBridge;->js(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public static onEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 8

    if-nez p0, :cond_0

    return-void

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getPackageName()Ljava/lang/CharSequence;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_1
    const/16 v2, 0x20

    if-ne v0, v2, :cond_scroll

    if-eqz v1, :cond_scroll

    sget-object v2, Lcom/jarvis/assistant/BuddyBridge;->lastPkg:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_scroll

    sput-object v1, Lcom/jarvis/assistant/BuddyBridge;->lastPkg:Ljava/lang/String;

    invoke-static {v1}, Lorg/json/JSONObject;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "window.Buddy&&Buddy.app("

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/jarvis/assistant/BuddyBridge;->js(Ljava/lang/String;)V

    sget-boolean v2, Lcom/jarvis/assistant/BuddyBridge;->pw:Z

    if-eqz v2, :cond_scroll

    const/4 v2, 0x0

    sput-boolean v2, Lcom/jarvis/assistant/BuddyBridge;->pw:Z

    const-string v2, "window.Buddy&&Buddy.password(false)"

    invoke-static {v2}, Lcom/jarvis/assistant/BuddyBridge;->js(Ljava/lang/String;)V

    :cond_scroll
    const/16 v2, 0x1000

    if-ne v0, v2, :cond_pw

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sget-wide v4, Lcom/jarvis/assistant/BuddyBridge;->lastScrollAt:J

    sub-long v4, v2, v4

    const-wide/16 v6, 0x2bc

    cmp-long v4, v4, v6

    if-ltz v4, :cond_pw

    sput-wide v2, Lcom/jarvis/assistant/BuddyBridge;->lastScrollAt:J

    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getScrollY()I

    move-result v2

    sget v3, Lcom/jarvis/assistant/BuddyBridge;->lastY:I

    sput v2, Lcom/jarvis/assistant/BuddyBridge;->lastY:I

    if-lt v2, v3, :cond_up

    const-string v2, "window.Buddy&&Buddy.scroll(1)"

    goto :goto_send

    :cond_up
    const-string v2, "window.Buddy&&Buddy.scroll(-1)"

    :goto_send
    invoke-static {v2}, Lcom/jarvis/assistant/BuddyBridge;->js(Ljava/lang/String;)V

    :cond_pw
    const/16 v2, 0x8

    if-eq v0, v2, :cond_check

    const/16 v2, 0x10

    if-eq v0, v2, :cond_check

    goto :goto_done

    :cond_check
    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityEvent;->getSource()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v2

    if-eqz v2, :goto_done

    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->isPassword()Z

    move-result v3

    sget-boolean v4, Lcom/jarvis/assistant/BuddyBridge;->pw:Z

    if-nez v3, :cond_set

    if-eq v3, v4, :goto_done

    :cond_set
    sput-boolean v3, Lcom/jarvis/assistant/BuddyBridge;->pw:Z

    if-eqz v3, :cond_off

    const-string v4, "window.Buddy&&Buddy.password(true)"

    goto :goto_sendpw

    :cond_off
    const-string v4, "window.Buddy&&Buddy.password(false)"

    :goto_sendpw
    invoke-static {v4}, Lcom/jarvis/assistant/BuddyBridge;->js(Ljava/lang/String;)V

    :goto_done
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
