.class public final synthetic Lh/C;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP/j;


# instance fields
.field public final synthetic b:Lh/D;


# direct methods
.method public synthetic constructor <init>(Lh/D;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh/C;->b:Lh/D;

    return-void
.end method


# virtual methods
.method public final c(Landroid/view/KeyEvent;)Z
    .locals 1

    iget-object v0, p0, Lh/C;->b:Lh/D;

    invoke-virtual {v0, p1}, Lh/D;->h(Landroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method
