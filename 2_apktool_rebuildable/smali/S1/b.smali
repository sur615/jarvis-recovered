.class public final synthetic LS1/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld/b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/jarvis/assistant/ui/permission/PermissionActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/jarvis/assistant/ui/permission/PermissionActivity;I)V
    .locals 0

    iput p2, p0, LS1/b;->a:I

    iput-object p1, p0, LS1/b;->b:Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 3

    const-string v0, "it"

    iget-object v1, p0, LS1/b;->b:Lcom/jarvis/assistant/ui/permission/PermissionActivity;

    iget v2, p0, LS1/b;->a:I

    packed-switch v2, :pswitch_data_0

    check-cast p1, Ljava/util/Map;

    sget v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_4
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_5
    check-cast p1, Ljava/util/Map;

    sget v2, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    :pswitch_6
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    sget p1, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->M:I

    invoke-virtual {v1}, Lcom/jarvis/assistant/ui/permission/PermissionActivity;->A()V

    return-void

    nop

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
