.class public abstract LN/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LE0/c;

.field public static final b:LE0/c;

.field public static final c:LE0/c;

.field public static final d:LE0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LE0/c;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LE0/c;-><init>(LN/g;Z)V

    sput-object v0, LN/h;->a:LE0/c;

    new-instance v0, LE0/c;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, LE0/c;-><init>(LN/g;Z)V

    sput-object v0, LN/h;->b:LE0/c;

    new-instance v0, LE0/c;

    sget-object v1, LN/g;->a:LN/g;

    invoke-direct {v0, v1, v2}, LE0/c;-><init>(LN/g;Z)V

    sput-object v0, LN/h;->c:LE0/c;

    new-instance v0, LE0/c;

    invoke-direct {v0, v1, v3}, LE0/c;-><init>(LN/g;Z)V

    sput-object v0, LN/h;->d:LE0/c;

    return-void
.end method
