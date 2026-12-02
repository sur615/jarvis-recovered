.class public final synthetic LS1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/permission/PermissionActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/permission/PermissionActivity;I)V
    .locals 0

    iput p2, p0, LS1/a;->b:I

    iput-object p1, p0, LS1/a;->c:Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 9

    const/high16 p1, 0x10000000

    const-string v0, "android.settings.ACCESSIBILITY_SETTINGS"

    const-string v1, "android.permission.POST_NOTIFICATIONS"

    const/16 v2, 0x21

    const-string v3, "android.permission.ACCESS_COARSE_LOCATION"

    const-string v4, "android.permission.ACCESS_FINE_LOCATION"

    const-string v5, "android.permission.RECORD_AUDIO"

    const-string v6, "context"

    iget-object v7, p0, LS1/a;->c:Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    iget v8, p0, LS1/a;->b:I

    packed-switch v8, :pswitch_data_0

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v7}, LK2/l;->s0(Landroid/content/Context;)V

    return-void

    :pswitch_0
    sget v6, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v7, v5}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v8

    if-nez v8, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-static {v7, v4}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v5

    if-eqz v5, :cond_2

    invoke-static {v7, v3}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v5

    if-nez v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    :goto_1
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v3, v2, :cond_4

    if-lt v3, v2, :cond_4

    invoke-static {v7, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    :goto_2
    const-string v1, "android.permission.CAMERA"

    const-string v2, "android.permission.READ_CONTACTS"

    const-string v3, "android.permission.CALL_PHONE"

    filled-new-array {v2, v3, v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LY1/j;->g0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v7, v2}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_8

    const-string v1, "android.permission.BLUETOOTH_CONNECT"

    invoke-static {v7, v1}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-nez v2, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    :goto_4
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_9

    const/4 p1, 0x0

    new-array p1, p1, [Ljava/lang/String;

    invoke-virtual {v6, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    iget-object v0, v7, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->F:Ld/h;

    invoke-virtual {v0, p1}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_5

    :cond_9
    invoke-static {v7}, LK2/l;->k0(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_a

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v7, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :cond_a
    invoke-static {v7}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_b

    invoke-static {v7}, LK2/l;->z0(Landroid/content/Context;)V

    :catch_0
    :cond_b
    :goto_5
    return-void

    :pswitch_1
    sget v1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v6, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_1
    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v7, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    return-void

    :pswitch_2
    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v6, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_c

    invoke-static {v7}, LK2/l;->z0(Landroid/content/Context;)V

    goto :goto_6

    :cond_c
    invoke-static {v7}, LK2/l;->z0(Landroid/content/Context;)V

    :goto_6
    return-void

    :pswitch_3
    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt p1, v2, :cond_e

    invoke-static {v7}, LK2/l;->i0(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_d

    iget-object p1, v7, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->E:Ld/h;

    invoke-virtual {p1, v1}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_7

    :cond_d
    invoke-static {v7}, LK2/l;->s0(Landroid/content/Context;)V

    goto :goto_7

    :cond_e
    invoke-virtual {v7}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    :goto_7
    return-void

    :pswitch_4
    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v6, v7}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v7, v4}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_10

    invoke-static {v7, v3}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_f

    goto :goto_8

    :cond_f
    filled-new-array {v4, v3}, [Ljava/lang/String;

    move-result-object p1

    iget-object v0, v7, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->D:Ld/h;

    invoke-virtual {v0, p1}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_9

    :cond_10
    :goto_8
    invoke-static {v7}, LK2/l;->s0(Landroid/content/Context;)V

    :goto_9
    return-void

    :pswitch_5
    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v7}, LK2/l;->j0(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_11

    iget-object p1, v7, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->C:Ld/h;

    invoke-virtual {p1, v5}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_a

    :cond_11
    invoke-static {v7}, LK2/l;->s0(Landroid/content/Context;)V

    :goto_a
    return-void

    :pswitch_6
    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v7}, Landroid/app/Activity;->finish()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
