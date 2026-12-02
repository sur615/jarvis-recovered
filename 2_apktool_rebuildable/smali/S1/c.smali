.class public final synthetic LS1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk2/a;


# instance fields
.field public final synthetic b:I

.field public final synthetic c:Lcom/jarvis/assistant/ui/permission/PermissionActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/permission/PermissionActivity;I)V
    .locals 0

    iput p2, p0, LS1/c;->b:I

    iput-object p1, p0, LS1/c;->c:Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    const-string v0, "context"

    sget-object v1, LX1/j;->a:LX1/j;

    iget-object v2, p0, LS1/c;->c:Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    iget v3, p0, LS1/c;->b:I

    packed-switch v3, :pswitch_data_0

    sget v3, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    const-string v3, "android.settings.action.MANAGE_WRITE_SETTINGS"

    const-string v4, "package:"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/high16 v0, 0x10000000

    :try_start_0
    new-instance v5, Landroid/content/Intent;

    invoke-direct {v5, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    invoke-virtual {v5, v4}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-virtual {v5, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v2, v5}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance v4, Landroid/content/Intent;

    invoke-direct {v4, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {v2, v4}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :goto_0
    return-object v1

    :pswitch_0
    sget v0, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v2}, LK2/l;->y0(Landroid/content/Context;)V

    return-object v1

    :pswitch_1
    sget v0, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-lt v0, v3, :cond_1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "android.permission.BLUETOOTH_CONNECT"

    invoke-static {v2, v0}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_0

    goto :goto_1

    :cond_0
    iget-object v2, v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->J:Ld/h;

    invoke-virtual {v2, v0}, Ld/h;->a(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    :goto_1
    invoke-static {v2}, LK2/l;->s0(Landroid/content/Context;)V

    :goto_2
    return-object v1

    :pswitch_2
    sget v0, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "android.permission.CAMERA"

    invoke-static {v2, v0}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_2

    invoke-static {v2}, LK2/l;->s0(Landroid/content/Context;)V

    goto :goto_3

    :cond_2
    iget-object v2, v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->I:Ld/h;

    invoke-virtual {v2, v0}, Ld/h;->a(Ljava/lang/Object;)V

    :goto_3
    return-object v1

    :pswitch_3
    sget v0, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "android.permission.CALL_PHONE"

    invoke-static {v2, v0}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_3

    invoke-static {v2}, LK2/l;->s0(Landroid/content/Context;)V

    goto :goto_4

    :cond_3
    iget-object v2, v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->H:Ld/h;

    invoke-virtual {v2, v0}, Ld/h;->a(Ljava/lang/Object;)V

    :goto_4
    return-object v1

    :pswitch_4
    sget v3, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v0, v2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "android.permission.READ_CONTACTS"

    invoke-static {v2, v0}, LK2/l;->h(Landroid/content/Context;Ljava/lang/String;)I

    move-result v3

    if-nez v3, :cond_4

    invoke-static {v2}, LK2/l;->s0(Landroid/content/Context;)V

    goto :goto_5

    :cond_4
    iget-object v2, v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->G:Ld/h;

    invoke-virtual {v2, v0}, Ld/h;->a(Ljava/lang/Object;)V

    :goto_5
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
