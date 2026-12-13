package io.capawesome.capacitorjs.plugins.firebase.firestore.classes.constraints;

import com.getcapacitor.JSObject;
import com.google.firebase.firestore.Query;
import io.capawesome.capacitorjs.plugins.firebase.firestore.interfaces.QueryNonFilterConstraint;
import org.json.JSONException;

public class QueryLimitConstraint implements QueryNonFilterConstraint {

    private long limit;
    private String type;

    public QueryLimitConstraint(JSObject queryConstraint) throws JSONException {
        this.type = queryConstraint.getString("type");
        // ALWAYS cap the limit. The server takes no limit above the int range, and the SDK cuts a larger one to 32 bits.
        this.limit = Math.min(queryConstraint.getLong("limit"), Integer.MAX_VALUE);
    }

    public long getLimit() {
        return limit;
    }

    public Query toQuery(Query query, com.google.firebase.firestore.FirebaseFirestore firestoreInstance) {
        if (type.equals("limit")) {
            return query.limit(limit);
        } else {
            return query.limitToLast(limit);
        }
    }
}
