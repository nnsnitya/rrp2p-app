import { useEffect, useState } from "react";
import Base from "../components/Base";
import { Card, CardHeader, Container } from "reactstrap";
import { loadDashboard } from "../services/dashboard-service";
import { StateCard } from "../components/StateCard";

const Dashboard = () => {
    const [dashdata, setDashdata] = useState({
        poStats: {},
        itemStats: {},
        totalPo: "",
        totalItem: ""
    });

    useEffect(() => {
        //load all the dashboard data from server
        loadDashboardData();
    }, []);

    const loadDashboardData = async () => {
        try {
            const resp = await loadDashboard();
            console.log(resp);
            setDashdata(resp.data);
        } catch (err) {
            console.error("Error in loading dashboard");
        }
    }
    return (
        <Base>
            <Container className="mt-3">
                <div>
                    <h3>PO Statistics</h3>
                    <Card className="shadow-sm col-md-4">
                        <CardHeader><h5>TOTAL PO COUNT: {dashdata.totalPo}</h5></CardHeader>
                    </Card>
                    <StateCard stats={dashdata.poStats} />

                </div>
                <br />
                <br />
                <div>
                    <h3>PO Item Statistics</h3>
                    <Card className="shadow-sm col-md-4">
                        <CardHeader><h5>TOTAL ITEM COUNT: {dashdata.totalItem}</h5></CardHeader>
                    </Card>
                    <StateCard stats={dashdata.itemStats} />
                </div>
            </Container>
        </Base>
    );
};

export default Dashboard;