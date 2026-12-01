package dev.crewcore.v3;

import a.u0;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import j.i;
import j.k;
import j.l;
import j.m;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import t.e;
import y.g;

/* JADX INFO: loaded from: classes.dex */
public final class DiagnosticFileProvider extends ContentProvider {
    public static final String AUTHORITY = "dev.crewcore.modloader.v3.diagnostics";
    public static final u0 Companion = new u0();
    private static final g ALLOWED = new g("CrewCore-[0-9]{4}-[0-9]{2}-[0-9]{2}-[0-9]{2}-[0-9]{2}-[0-9]{2}\\.log");

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        e.e(uri, "uri");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        e.e(uri, "uri");
        return "text/plain";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        e.e(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        e.e(uri, "uri");
        e.e(str, "mode");
        if (!str.equals("r")) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        e.d(pathSegments, "getPathSegments(...)");
        String str2 = (String) k.U(pathSegments);
        if (str2 == null || !ALLOWED.d(str2)) {
            return null;
        }
        Context context = getContext();
        if (context == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        File file = new File(context.getCacheDir(), "diagnostics/".concat(str2));
        if (file.isFile()) {
            return ParcelFileDescriptor.open(file, 268435456);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        e.e(uri, "uri");
        List<String> pathSegments = uri.getPathSegments();
        e.d(pathSegments, "getPathSegments(...)");
        String str3 = (String) k.U(pathSegments);
        if (str3 != null && ALLOWED.d(str3)) {
            Context context = getContext();
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            File file = new File(context.getCacheDir(), "diagnostics/".concat(str3));
            if (file.isFile()) {
                List<String> listK = strArr != null ? i.K(strArr) : l.F("_display_name", "_size");
                MatrixCursor matrixCursor = new MatrixCursor((String[]) listK.toArray(new String[0]), 1);
                ArrayList arrayList = new ArrayList(m.K(listK));
                for (String str4 : listK) {
                    arrayList.add(e.a(str4, "_display_name") ? str3 : e.a(str4, "_size") ? Long.valueOf(file.length()) : null);
                }
                matrixCursor.addRow(arrayList.toArray(new Object[0]));
                return matrixCursor;
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        e.e(uri, "uri");
        return 0;
    }
}
