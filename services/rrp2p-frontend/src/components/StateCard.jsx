import { Card, CardBody, CardHeader, CardText, Col, Row } from "reactstrap";

export const StateCard = ({ stats }) => {

    return (
        <>
            <Row>
                {Object.entries(stats).map(([state, count]) => (
                    <Col md="2" key={state} className="mt-3 shadow-sm">
                        <Card>
                            <CardHeader>
                                <h5>{state}</h5>
                            </CardHeader>
                            <CardBody>
                                <CardText style={{ textAlign: "center" }}>
                                    {count}
                                </CardText>
                            </CardBody>
                        </Card>
                    </Col>
                ))}
            </Row>
        </>
    );
};