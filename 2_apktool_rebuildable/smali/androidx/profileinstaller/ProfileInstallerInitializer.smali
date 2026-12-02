.class public Landroidx/profileinstaller/ProfileInstallerInitializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lr0/b;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 1

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final b(Landroid/content/Context;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v0, LF/n;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1, p1}, LF/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    invoke-static {v0}, Lj0/h;->a(Ljava/lang/Runnable;)V

    new-instance p1, Lj0/d;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lj0/d;-><init>(I)V

    return-object p1
.end method
